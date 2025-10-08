package uk2;

import pp2.va;
import wq4.jp1;
import wq4.vi2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class l2 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f373779a;

    /* renamed from: b, reason: collision with root package name */
    public final va f373780b;

    public l2(tb2.e eVar, va vaVar) {
        this.f373779a = eVar;
        this.f373780b = vaVar;
    }

    @Override // j11.z0
    public void a() {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("live:");
        tb2.e eVar = this.f373779a;
        sb6.append((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" onAppBrandProcessDied!");
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramUICallback", sb6.toString(), null);
        c6 c6Var = eVar != null ? (c6) eVar.a(c6.class) : null;
        if (c6Var == null) {
            return;
        }
        c6Var.B = false;
    }

    @Override // j11.z0
    public void b() {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("live:");
        tb2.e eVar = this.f373779a;
        sb6.append((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" luanchMiniProgram error!");
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramUICallback", sb6.toString(), null);
        c6 c6Var = eVar != null ? (c6) eVar.a(c6.class) : null;
        if (c6Var == null) {
            return;
        }
        c6Var.B = false;
    }

    @Override // j11.z0
    public void c(String str) {
        vi2 vi2VarF;
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("live:");
        tb2.e eVar = this.f373779a;
        sb6.append((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" onTriggerHalfScreenShare ");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramUICallback", sb6.toString(), null);
        if ((str == null || str.length() == 0) || (vi2VarF = md2.w.f304256a.f(str)) == null) {
            return;
        }
        kotlin.jvm.internal.o.f(com.tencent.mm.sdk.platformtools.a3.f181960a, "getContext(...)");
        kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new k2(vi2VarF, null), 3, null);
    }

    @Override // j11.z0
    public void d() {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("live:");
        tb2.e eVar = this.f373779a;
        sb6.append((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" onAppBrandUIEnter!");
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramUICallback", sb6.toString(), null);
        c6 c6Var = eVar != null ? (c6) eVar.a(c6.class) : null;
        if (c6Var == null) {
            return;
        }
        c6Var.B = true;
    }

    @Override // j11.z0
    public void e(boolean z16) {
        jp1 jp1Var;
        StringBuilder sb6 = new StringBuilder("live:");
        tb2.e eVar = this.f373779a;
        sb6.append((eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? null : Long.valueOf(jp1Var.getLong(0)));
        sb6.append(" onAppBrandUIExit isFinish:");
        sb6.append(z16);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("MiniProgramUICallback", sb6.toString(), null);
        c6 c6Var = eVar != null ? (c6) eVar.a(c6.class) : null;
        if (c6Var != null) {
            c6Var.B = false;
        }
        va vaVar = this.f373780b;
        if (vaVar != null) {
            vaVar.a();
        }
    }
}
