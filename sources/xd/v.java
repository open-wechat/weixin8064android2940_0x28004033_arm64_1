package xd;

import com.tencent.mm.game.liblockstep.LockStepNative;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f422578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LockStepNative.ILockStepListener f422579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LockStepNative.ILockStepReportListener f422580f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z f422581g;

    public v(z zVar, com.tencent.mm.plugin.appbrand.jsruntime.t tVar, LockStepNative.ILockStepListener iLockStepListener, LockStepNative.ILockStepReportListener iLockStepReportListener) {
        this.f422581g = zVar;
        this.f422578d = tVar;
        this.f422579e = iLockStepListener;
        this.f422580f = iLockStepReportListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("Luggage.LockStepNativeInstallHelper", "createLockStepBinding setCallback ", null);
        z zVar = this.f422581g;
        if (zVar.f422597a != null) {
            m2.j("Luggage.LockStepNativeInstallHelper", "createLockStepBinding lockStepNative != null", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.l0 l0Var = (com.tencent.mm.plugin.appbrand.jsruntime.l0) this.f422578d.r0(com.tencent.mm.plugin.appbrand.jsruntime.l0.class);
        if (l0Var == null) {
            m2.e("Luggage.LockStepNativeInstallHelper", "createLockStepBinding v8Addon is null", null);
            return;
        }
        if (zVar.f422599c) {
            zVar.f422597a = new LockStepNative(l0Var.Q(), l0Var.L(), l0Var.B());
        } else {
            zVar.f422597a = new LockStepNative(l0Var.Q(), l0Var.L(), 0L);
        }
        m2.j("Luggage.LockStepNativeInstallHelper", "createLockStepBinding setCallback ret:%d", Integer.valueOf(zVar.f422597a.setCallback(this.f422579e, this.f422580f)));
    }
}
