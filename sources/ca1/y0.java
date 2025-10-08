package ca1;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;

/* loaded from: classes6.dex */
public class y0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f21248a;

    public y0(z0 z0Var) {
        this.f21248a = z0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaLaunchAppNotifyHandler", "onEnterForeground", null);
        this.f21248a.f21256e = true;
        ((com.tencent.mm.booter.notification.z) ((gd3.i) bv4.n0.c(gd3.i.class))).aa(53);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PCWxaLaunchAppNotifyHandler", "onExitForeground", null);
        z0 z0Var = this.f21248a;
        if (z0Var.f21256e) {
            z0Var.f21255d = false;
            AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this);
            z0Var.f21256e = false;
        }
    }
}
