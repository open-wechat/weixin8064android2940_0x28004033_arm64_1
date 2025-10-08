package y62;

import android.os.Bundle;
import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes.dex */
public final class p implements pp4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f431450a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tb2.e f431451b;

    public p(q qVar, tb2.e eVar) {
        this.f431450a = qVar;
        this.f431451b = eVar;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        q qVar = this.f431450a;
        com.tencent.mm.sdk.platformtools.m2.j(qVar.f431508m, "doMiniWindow onResultAllow", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        md2.k4 k4Var = md2.k4.f304092a;
        tb2.e eVar = this.f431451b;
        if (k4Var.X1(eVar) || k4Var.D1(eVar)) {
            if (di0.b.T1 == null) {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.LiveCoreSecondaryDevice", "createInstance", new Object[0]);
                di0.b.T1 = new di0.b();
            }
            di0.b bVar = di0.b.T1;
            kotlin.jvm.internal.o.d(bVar);
            bVar.D.f381727a = true;
        } else {
            if (th0.q.Q1 == null) {
                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
            }
            th0.q qVar2 = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar2);
            qVar2.D.f381727a = true;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 2);
        bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 12);
        qVar.L3(aj0.b.B, bundle);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        h4Var.U = true;
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
        h4Var.V = false;
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        q qVar = this.f431450a;
        com.tencent.mm.sdk.platformtools.m2.j(qVar.f431508m, "doMiniWindow onResultCancel", null);
        d72.b.M3(qVar, aj0.b.G, null, 2, null);
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        q qVar = this.f431450a;
        com.tencent.mm.sdk.platformtools.m2.j(qVar.f431508m, "doMiniWindow onResultRefuse", null);
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        d72.b.M3(qVar, aj0.b.E, null, 2, null);
    }
}
