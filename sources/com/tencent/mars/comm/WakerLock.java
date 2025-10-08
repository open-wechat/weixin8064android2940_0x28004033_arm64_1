package com.tencent.mars.comm;

import android.content.Context;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import ie0.a;
import java.util.HashMap;
import java.util.Iterator;
import jf0.c;
import jf0.d;
import jf0.g;
import jf0.h;

/* loaded from: classes10.dex */
public class WakerLock {
    private static final String TAG = "MicroMsg.WakerLock";
    private static long lastChecktime = 0;
    private static boolean sReentrantGuard = true;
    private static Boolean shouldLock;
    private byte _hellAccFlag_;
    private IAutoUnlockCallback autoUnlockCallback;
    private Context context;
    private String mCreatePosStackLine;
    private q3 mHandler;
    private Runnable mReleaser;
    private PowerManager.WakeLock wakeLock;

    /* renamed from: com.tencent.mars.comm.WakerLock$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (WakerLock.this.wakeLock.isHeld()) {
                m2.s(WakerLock.TAG, "unlock by timeout handler! [%d,%d] @[%s]", Integer.valueOf(WakerLock.this.hashCode()), Integer.valueOf(WakerLock.this.wakeLock.hashCode()), WakerLock.this.mCreatePosStackLine);
                WakerLock.this.unLock();
                if (WakerLock.this.autoUnlockCallback != null) {
                    WakerLock.this.autoUnlockCallback.autoUnlockCallback();
                }
            }
        }
    }

    public interface IAutoUnlockCallback {
        void autoUnlockCallback();
    }

    public WakerLock(Context context, String str, IAutoUnlockCallback iAutoUnlockCallback) {
        this(context, str);
        this.autoUnlockCallback = iAutoUnlockCallback;
    }

    private String getCallerStack() {
        for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
            if (!stackTraceElement.getClassName().contains(WakerLock.class.getName())) {
                return stackTraceElement.toString();
            }
        }
        return "<native>";
    }

    public static void setReentrantGuard(boolean z16) {
        sReentrantGuard = z16;
    }

    public void finalize() throws Throwable {
        m2.j(TAG, "finalize unlock [%d,%d] @[%s]", Integer.valueOf(hashCode()), Integer.valueOf(this.wakeLock.hashCode()), this.mCreatePosStackLine);
        unLock();
        super.finalize();
    }

    public String getCreatePosStackLine() {
        return this.mCreatePosStackLine;
    }

    public int innerWakeLockHashCode() {
        return this.wakeLock.hashCode();
    }

    public boolean isLocking() {
        try {
            boolean zIsHeld = this.wakeLock.isHeld();
            m2.j(TAG, "check is held [%d,%d] :%b caller:[%s] @[%s]", Integer.valueOf(hashCode()), Integer.valueOf(this.wakeLock.hashCode()), Boolean.valueOf(zIsHeld), getCallerStack(), getCreatePosStackLine());
            return zIsHeld;
        } catch (Exception e16) {
            m2.n(TAG, e16, "", "");
            return false;
        }
    }

    public void lock(long j16) {
        lock(j16, getCallerStack());
    }

    public void unLock() {
        if (this.wakeLock.isHeld()) {
            this.mHandler.removeCallbacks(this.mReleaser);
            synchronized (h.f279611c) {
                d dVar = (d) h.f279609a.get(hashCode());
                if (dVar != null) {
                    q3 q3Var = h.f279610b;
                    if (dVar.f279591a) {
                        dVar.f279591a = false;
                        q3Var.removeCallbacks(dVar.f279592b);
                    }
                    Iterator it = ((HashMap) dVar.f279593c).values().iterator();
                    while (it.hasNext()) {
                        g.a(((c) it.next()).f279589a, false);
                    }
                    ((HashMap) dVar.f279593c).clear();
                }
            }
            m2.j(TAG, "unlock [%d,%d] caller:[%s] @[%s]", Integer.valueOf(hashCode()), Integer.valueOf(this.wakeLock.hashCode()), getCallerStack(), getCreatePosStackLine());
            try {
                PowerManager.WakeLock wakeLock = this.wakeLock;
                a.c(wakeLock, "com/tencent/mars/comm/WakerLock", "unLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLock.release();
                a.f(wakeLock, "com/tencent/mars/comm/WakerLock", "unLock", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            } catch (Exception e16) {
                m2.n(TAG, e16, "", "");
            }
        }
    }

    public void lock() {
        lock(getCallerStack());
    }

    public WakerLock(Context context, String str) {
        this(context, str, 1);
    }

    public void lock(String str) {
        lock(-1L, str);
    }

    public WakerLock(Context context, String str, int i16) {
        this.mCreatePosStackLine = null;
        this.wakeLock = null;
        this.mHandler = null;
        this.autoUnlockCallback = null;
        this.mReleaser = new Runnable() { // from class: com.tencent.mars.comm.WakerLock.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (WakerLock.this.wakeLock.isHeld()) {
                    m2.s(WakerLock.TAG, "unlock by timeout handler! [%d,%d] @[%s]", Integer.valueOf(WakerLock.this.hashCode()), Integer.valueOf(WakerLock.this.wakeLock.hashCode()), WakerLock.this.mCreatePosStackLine);
                    WakerLock.this.unLock();
                    if (WakerLock.this.autoUnlockCallback != null) {
                        WakerLock.this.autoUnlockCallback.autoUnlockCallback();
                    }
                }
            }
        };
        this.mCreatePosStackLine = getCallerStack();
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(i16, str);
        this.wakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        this.mHandler = new q3(context.getMainLooper());
        this.context = context;
        m2.j(TAG, "init [%d,%d] @[%s]", Integer.valueOf(hashCode()), Integer.valueOf(this.wakeLock.hashCode()), this.mCreatePosStackLine);
    }

    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0147: MOVE (r0 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:115:0x0146 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00f5 A[Catch: all -> 0x0145, Exception -> 0x0149, TryCatch #4 {all -> 0x0145, blocks: (B:92:0x002d, B:100:0x0093, B:102:0x0098, B:104:0x00f5, B:105:0x00fd, B:98:0x007e), top: B:149:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00fd A[Catch: all -> 0x0145, Exception -> 0x0149, TRY_LEAVE, TryCatch #4 {all -> 0x0145, blocks: (B:92:0x002d, B:100:0x0093, B:102:0x0098, B:104:0x00f5, B:105:0x00fd, B:98:0x007e), top: B:149:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void lock(long r23, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mars.comm.WakerLock.lock(long, java.lang.String):void");
    }
}
