package xd;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f422584d;

    public x(z zVar) {
        this.f422584d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f422584d) {
            if (this.f422584d.f422597a != null) {
                m2.j("Luggage.LockStepNativeInstallHelper", "DestroyTask destoryLockStep", null);
                this.f422584d.f422597a.destoryLockStep();
                this.f422584d.f422597a = null;
            } else {
                m2.j("Luggage.LockStepNativeInstallHelper", "DestroyTask lockStepNative is null", null);
            }
        }
    }
}
