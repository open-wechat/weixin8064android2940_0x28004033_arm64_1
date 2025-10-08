package qo4;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;

/* loaded from: classes9.dex */
public class g0 extends o2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f338506a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Context context, j0 j0Var) {
        super(context);
        this.f338506a = j0Var;
    }

    @Override // j11.z0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onAppBrandProcessDied#buildWeAppStartCallback", null);
        this.f338506a.c();
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onAppBrandPreconditionError#buildWeAppStartCallback", null);
        this.f338506a.c();
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void c(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onTriggerHalfScreenShare#buildWeAppStartCallback, token: " + str, null);
    }

    @Override // j11.z0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onAppBrandUIEnter#buildWeAppStartCallback", null);
        this.f338506a.c();
        ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
    }

    @Override // j11.z0
    public void e(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onAppBrandUIExit#buildWeAppStartCallback, isFinish: " + z16, null);
    }

    @Override // j11.z0
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onStartAppBrandUI#buildWeAppStartCallback", null);
        rd5.u0 u0Var = rd5.t0.f344539d;
        final j0 j0Var = this.f338506a;
        Runnable runnable = new Runnable() { // from class: qo4.g0$$a
            @Override // java.lang.Runnable
            public final void run() {
                j0Var.c();
                ((oc) ((b5) bv4.n0.c(b5.class))).Na(this);
            }
        };
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(runnable, 5000L, false);
    }
}
