package com.tencent.kinda.framework.app;

import android.os.SystemClock;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.IShakeCheckingManager;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import wp4.c;
import wp4.d;

/* loaded from: classes10.dex */
public class KindaShakeCheckingManager implements IShakeCheckingManager {
    private static final int CONTINUE_SHAKE_INTERVAL = 80;
    private static final int FIRST_SHAKE_INTERVAL = 1200;
    private VoidCallback delayNotifyCallback;
    private long lastShakeTime;
    private VoidCallback shakeCallBack;
    private d shakeSensor;
    private final String TAG = "KindaShakeCheckingManager";
    private boolean isStartShake = false;
    private boolean isInvokeCallback = false;
    private int delayNotifyMs = 3000;
    private Runnable delayNofiyRunnable = new Runnable() { // from class: com.tencent.kinda.framework.app.KindaShakeCheckingManager.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KindaShakeCheckingManager.this.isInvokeCallback || KindaShakeCheckingManager.this.delayNotifyCallback == null) {
                return;
            }
            KindaShakeCheckingManager.this.delayNotifyCallback.call();
        }
    };

    /* renamed from: com.tencent.kinda.framework.app.KindaShakeCheckingManager$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KindaShakeCheckingManager.this.isInvokeCallback || KindaShakeCheckingManager.this.delayNotifyCallback == null) {
                return;
            }
            KindaShakeCheckingManager.this.delayNotifyCallback.call();
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaShakeCheckingManager$2 */
    public class AnonymousClass2 extends c {
        public AnonymousClass2() {
        }

        @Override // wp4.c
        public void onRelease() {
        }

        @Override // wp4.c
        public void onShake(boolean z16) {
            m2.j("KindaShakeCheckingManager", "onShake", null);
            long j16 = KindaShakeCheckingManager.this.lastShakeTime;
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            if (KindaShakeCheckingManager.this.isStartShake) {
                if (jElapsedRealtime < 80) {
                    return;
                }
            } else if (jElapsedRealtime < 1200) {
                return;
            }
            KindaShakeCheckingManager.this.lastShakeTime = SystemClock.elapsedRealtime();
            KindaShakeCheckingManager.this.isStartShake = true;
            if (KindaShakeCheckingManager.this.isInvokeCallback) {
                return;
            }
            KindaShakeCheckingManager.this.isInvokeCallback = true;
            if (KindaShakeCheckingManager.this.shakeCallBack != null) {
                KindaShakeCheckingManager.this.shakeCallBack.call();
            }
        }
    }

    @Override // com.tencent.kinda.gen.IShakeCheckingManager
    public void playShakeMatch(boolean z16) {
        if (z16) {
            z5.b(KindaContext.get(), R.string.j2u);
        } else {
            z5.b(KindaContext.get(), R.string.j34);
        }
    }

    @Override // com.tencent.kinda.gen.IShakeCheckingManager
    public void playShakeSound() {
        if (KindaContext.get() != null) {
            z5.b(KindaContext.get(), R.string.j3j);
        } else {
            m2.e("KindaShakeCheckingManager", "[playShakeSound] KindaContext.get() == null", null);
        }
    }

    @Override // com.tencent.kinda.gen.IShakeCheckingManager
    public void setDelayNotifyCallBackImpl(VoidCallback voidCallback, int i16) {
        this.delayNotifyCallback = voidCallback;
        this.delayNotifyMs = i16;
    }

    @Override // com.tencent.kinda.gen.IShakeCheckingManager
    public void setOnShakeCallBackImpl(VoidCallback voidCallback) {
        this.shakeCallBack = voidCallback;
    }

    @Override // com.tencent.kinda.gen.IShakeCheckingManager
    public void startCheck() {
        d dVar = new d(KindaContext.get());
        this.shakeSensor = dVar;
        dVar.b(new c() { // from class: com.tencent.kinda.framework.app.KindaShakeCheckingManager.2
            public AnonymousClass2() {
            }

            @Override // wp4.c
            public void onRelease() {
            }

            @Override // wp4.c
            public void onShake(boolean z16) {
                m2.j("KindaShakeCheckingManager", "onShake", null);
                long j16 = KindaShakeCheckingManager.this.lastShakeTime;
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
                if (KindaShakeCheckingManager.this.isStartShake) {
                    if (jElapsedRealtime < 80) {
                        return;
                    }
                } else if (jElapsedRealtime < 1200) {
                    return;
                }
                KindaShakeCheckingManager.this.lastShakeTime = SystemClock.elapsedRealtime();
                KindaShakeCheckingManager.this.isStartShake = true;
                if (KindaShakeCheckingManager.this.isInvokeCallback) {
                    return;
                }
                KindaShakeCheckingManager.this.isInvokeCallback = true;
                if (KindaShakeCheckingManager.this.shakeCallBack != null) {
                    KindaShakeCheckingManager.this.shakeCallBack.call();
                }
            }
        });
        boolean z16 = x8.f182599a;
        this.lastShakeTime = SystemClock.elapsedRealtime();
        x3.l(this.delayNofiyRunnable);
        x3.i(this.delayNofiyRunnable, this.delayNotifyMs);
    }

    @Override // com.tencent.kinda.gen.IShakeCheckingManager
    public void stopCheck() {
        d dVar = this.shakeSensor;
        if (dVar != null) {
            dVar.c();
            this.shakeSensor = null;
        }
        this.isInvokeCallback = false;
        this.isStartShake = false;
        x3.l(this.delayNofiyRunnable);
    }
}
