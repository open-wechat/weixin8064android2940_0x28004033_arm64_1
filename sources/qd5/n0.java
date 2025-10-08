package qd5;

/* loaded from: classes15.dex */
public class n0 implements od5.a {

    /* renamed from: a */
    public final /* synthetic */ p0 f335769a;

    public n0(p0 p0Var) {
        this.f335769a = p0Var;
    }

    @Override // od5.a
    public void a(int i16, String str) {
        gd5.h.f("Soter.TaskPrepareAppSecureKey", "soter: app secure key generate failed. errcode: %d, errmsg: %s", Integer.valueOf(i16), str);
        String str2 = gd5.j.a().f237615a;
        p0 p0Var = this.f335769a;
        p0Var.h(str2, 0);
        p0Var.b(new ld5.c(i16, str));
    }

    @Override // od5.a
    public void onSuccess() {
        gd5.h.c("Soter.TaskPrepareAppSecureKey", "soter: app secure key generate successfully. start upload ask", new Object[0]);
        p0 p0Var = this.f335769a;
        if (p0Var.f335773c != null) {
            p0Var.h(gd5.j.a().f237615a, 2);
        } else {
            p0Var.h(gd5.j.a().f237615a, 0);
        }
        p0Var.getClass();
        gd5.r rVarC = dd5.a.c();
        if (rVarC == null) {
            gd5.h.b("Soter.TaskPrepareAppSecureKey", "soter: ask model is null even after generation. fatal error", new Object[0]);
            dd5.a.r();
            p0Var.b(new ld5.c(3, "ask model is null even after generation."));
            return;
        }
        pd5.e eVar = p0Var.f335773c;
        if (eVar == null) {
            gd5.h.a("Soter.TaskPrepareAppSecureKey", "soter: not provide network wrapper instance. please check if it is what you want. we treat it as normal", new Object[0]);
            p0Var.b(new ld5.c(0, "treat as normal because you do not provide the net wrapper", rVarC));
        } else {
            eVar.k(new pd5.c(rVarC.f237630g, rVarC.f237628e));
            eVar.D(new o0(p0Var, rVarC));
            eVar.z();
        }
    }
}
