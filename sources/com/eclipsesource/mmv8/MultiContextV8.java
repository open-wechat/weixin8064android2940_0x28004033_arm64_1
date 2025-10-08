package com.eclipsesource.mmv8;

import com.eclipsesource.mmv8.utils.MemoryManager;

/* loaded from: classes8.dex */
public final class MultiContextV8 {
    private final V8ContextSessionMgr contextSessionMgr;

    /* renamed from: v8 */
    private final V8 f25622v8;

    private MultiContextV8() {
        this(null);
    }

    public static MultiContextV8 createMultiContextV8() {
        return new MultiContextV8();
    }

    public V8Context createContext(int i16) {
        try {
            V8TracerAccessible.beginSection("CreateContext");
            long jCreateV8Context = this.f25622v8.createV8Context(i16);
            V8TracerAccessible.endSection();
            return new V8ContextWrapper(this, jCreateV8Context).context();
        } catch (Throwable th6) {
            V8TracerAccessible.endSection();
            throw th6;
        }
    }

    public V8Context createContextFromSnapshot(int i16, int i17) {
        try {
            V8TracerAccessible.beginSection("CreateContextFromSnapshot");
            long jCreateV8ContextFromSnapshot = this.f25622v8.createV8ContextFromSnapshot(i16, i17);
            V8TracerAccessible.endSection();
            if (0 == jCreateV8ContextFromSnapshot) {
                return null;
            }
            return new V8ContextWrapper(this, jCreateV8ContextFromSnapshot).context();
        } catch (Throwable th6) {
            V8TracerAccessible.endSection();
            throw th6;
        }
    }

    public MemoryManager createMemoryManager() {
        return new MemoryManager(this.f25622v8);
    }

    public V8Context createNodeMainContextFromSnapshot(int i16) {
        try {
            V8TracerAccessible.beginSection("CreateNodeMainContextFromSnapshot");
            long jCreateV8NodeMainContextFromSnapshot = this.f25622v8.createV8NodeMainContextFromSnapshot(i16);
            V8TracerAccessible.endSection();
            if (0 == jCreateV8NodeMainContextFromSnapshot) {
                return null;
            }
            return new V8ContextWrapper(this, jCreateV8NodeMainContextFromSnapshot).context();
        } catch (Throwable th6) {
            V8TracerAccessible.endSection();
            throw th6;
        }
    }

    public void debugDestroy() {
        this.f25622v8.debugDestroy();
    }

    public void debuggerMessageLoop() {
        this.f25622v8.debuggerMessageLoop();
    }

    public void enterContext(V8ContextWrapper v8ContextWrapper) {
        this.contextSessionMgr.enterContext(v8ContextWrapper);
    }

    public long getIsolatePtr() {
        return this.f25622v8.getIsolatePtr();
    }

    public long getUVLoopPtr() {
        return this.f25622v8.getUVLoopPtr();
    }

    public V8 getV8() {
        return this.f25622v8;
    }

    public V8Locker getV8Locker() {
        return this.f25622v8.getLocker();
    }

    public void markSnapshotNotNeed() {
        this.f25622v8.markSnapshotNotNeed();
    }

    public void memoryPressureNotification(int i16) {
        this.f25622v8.memoryPressureNotification(i16);
    }

    public void release() {
        this.f25622v8.release();
    }

    public void releaseContext(V8ContextWrapper v8ContextWrapper) {
        this.contextSessionMgr.releaseContext(v8ContextWrapper);
    }

    public void setMinimalCodeLength(int i16) {
        this.f25622v8.setMinimalCodeLength(i16);
    }

    public void waitForDebugger(String str, boolean z16) {
        this.f25622v8.waitForDebugger(str, z16);
    }

    public void waitForDebuggerWithContexts(String str, long[] jArr, String[] strArr) {
        this.f25622v8.waitForDebuggerWithContexts(str, jArr, strArr);
    }

    private MultiContextV8(String str) {
        this(str, null, null, 2);
    }

    public static MultiContextV8 createMultiContextV8(String str) {
        return new MultiContextV8(str);
    }

    private MultiContextV8(String str, String str2, byte[] bArr, int i16) {
        this(str, str2, bArr, null, false, i16);
    }

    public static MultiContextV8 createMultiContextV8(String str, byte[] bArr, int i16) {
        return new MultiContextV8(null, str, bArr, i16);
    }

    private MultiContextV8(String str, String str2, byte[] bArr, String str3, boolean z16, int i16) {
        this.f25622v8 = V8.createV8Runtime(str, null, false, str2, bArr, str3, z16, i16);
        this.contextSessionMgr = new V8ContextSessionMgr(getV8());
    }

    public static MultiContextV8 createMultiContextV8(String str, String str2, byte[] bArr, int i16) {
        return new MultiContextV8(str, str2, bArr, i16);
    }

    public static MultiContextV8 createMultiContextV8(String str, String str2, byte[] bArr, String str3, boolean z16, int i16) {
        return new MultiContextV8(str, str2, bArr, str3, z16, i16);
    }
}
