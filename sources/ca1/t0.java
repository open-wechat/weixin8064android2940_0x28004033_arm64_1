package ca1;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;

/* loaded from: classes6.dex */
public class t0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f21223a;

    public t0(u0 u0Var) {
        this.f21223a = u0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaJsapiNotifyOpenUrlHandler", "onEnterForeground", null);
        this.f21223a.f21232e = true;
        ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).aa(51);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaJsapiNotifyOpenUrlHandler", "onExitForeground", null);
        u0 u0Var = this.f21223a;
        if (u0Var.f21232e) {
            u0Var.f21231d = false;
            AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this);
            u0Var.f21232e = false;
        }
    }
}
