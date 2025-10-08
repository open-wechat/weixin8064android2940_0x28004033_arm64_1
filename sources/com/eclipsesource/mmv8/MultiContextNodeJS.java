package com.eclipsesource.mmv8;

import android.os.SystemClock;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;

/* loaded from: classes8.dex */
public final class MultiContextNodeJS {
    private static final String GLOBAL = "global";
    public CreateStats createStats = null;
    private final V8Context mainContext;
    private final MultiContextV8 mv8;

    public static class CreateStats {
        public final long isolateCreateDurationMills;
        public final long mainContextCreateDurationMills;
        public final long nodeEnvCreateDurationMills;

        public CreateStats(long j16, long j17, long j18) {
            this.isolateCreateDurationMills = j16;
            this.mainContextCreateDurationMills = j17;
            this.nodeEnvCreateDurationMills = j18;
        }
    }

    private MultiContextNodeJS(MultiContextV8 multiContextV8, V8Context v8Context) {
        this.mv8 = multiContextV8;
        this.mainContext = v8Context;
    }

    public static MultiContextNodeJS createMultiContextNodeJS(int i16) {
        return createMultiContextNodeJS(i16, null, null, false);
    }

    public void closeUVLoop() {
        this.mv8.getV8().closeUVLoop();
    }

    public void debugDestroy() {
        this.mv8.debugDestroy();
    }

    public void debuggerMessageLoop() {
        this.mv8.debuggerMessageLoop();
    }

    public V8Context getMainContext() {
        return this.mainContext;
    }

    public MultiContextV8 getRuntime() {
        return this.mv8;
    }

    public boolean handleMessage(boolean z16) {
        this.mv8.getV8().checkThread();
        return this.mv8.getV8().pumpMessageLoop(z16);
    }

    public boolean isRunning() {
        this.mv8.getV8().checkThread();
        return this.mv8.getV8().isRunning();
    }

    public void nativeDispatch() {
        this.mv8.getV8().nativeDispatch();
    }

    public void nativeMessageLoop() {
        this.mv8.getV8().checkThread();
        this.mv8.getV8().nativeMessageLoop();
    }

    public void release() {
        this.mv8.getV8().checkThread();
        if (!this.mainContext.isReleased()) {
            this.mainContext.release();
        }
        this.mv8.release();
    }

    public void waitForDebugger(String str, boolean z16) {
        this.mv8.waitForDebugger(str, z16);
    }

    public void wakeUpUVLoop() {
        this.mv8.getV8().wakeUpUVLoop();
    }

    public static MultiContextNodeJS createMultiContextNodeJS(int i16, String str, byte[] bArr, boolean z16) {
        return createMultiContextNodeJS(i16, CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX, str, bArr, null, false, z16, 2);
    }

    public static MultiContextNodeJS createMultiContextNodeJS(int i16, int i17, String str, byte[] bArr, String str2, boolean z16, boolean z17, int i18) {
        V8Context v8ContextCreateContext;
        MultiContextV8 multiContextV8CreateMultiContextV8 = MultiContextV8.createMultiContextV8(GLOBAL, str, bArr, str2, z16, i18);
        long j16 = multiContextV8CreateMultiContextV8.getV8().isolateCreateDurationMills;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX != i17) {
            if (z16 && CreateSnapshotResult.Success.NODE_MAIN_CONTEXT_INDEX != i17) {
                multiContextV8CreateMultiContextV8.release();
                throw new V8RuntimeException("Node is snapshot but main context snapshot index is not 0");
            }
            if (z16) {
                v8ContextCreateContext = multiContextV8CreateMultiContextV8.createNodeMainContextFromSnapshot(i16);
            } else {
                v8ContextCreateContext = multiContextV8CreateMultiContextV8.createContextFromSnapshot(i16, i17);
            }
            if (v8ContextCreateContext == null) {
                multiContextV8CreateMultiContextV8.release();
                throw new V8RuntimeException("Create mainContext from snapshot fail");
            }
        } else {
            v8ContextCreateContext = multiContextV8CreateMultiContextV8.createContext(i16);
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        MultiContextNodeJS multiContextNodeJS = new MultiContextNodeJS(multiContextV8CreateMultiContextV8, v8ContextCreateContext);
        if (z17) {
            multiContextV8CreateMultiContextV8.getV8().enableNativeTrans();
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        try {
            V8TracerAccessible.beginSection("CreateNode");
            if (!multiContextV8CreateMultiContextV8.getV8Locker().hasLock()) {
                multiContextV8CreateMultiContextV8.getV8Locker().acquire();
            }
            multiContextV8CreateMultiContextV8.getV8().createNodeRuntime();
            multiContextV8CreateMultiContextV8.getV8Locker().release();
            V8TracerAccessible.endSection();
            multiContextNodeJS.createStats = new CreateStats(j16, jElapsedRealtime2, SystemClock.elapsedRealtime() - jElapsedRealtime3);
            return multiContextNodeJS;
        } catch (Throwable th6) {
            multiContextV8CreateMultiContextV8.getV8Locker().release();
            V8TracerAccessible.endSection();
            throw th6;
        }
    }
}
