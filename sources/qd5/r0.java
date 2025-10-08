package qd5;

/* loaded from: classes15.dex */
public class r0 implements od5.a {

    /* renamed from: a */
    public final /* synthetic */ t0 f335780a;

    public r0(t0 t0Var) {
        this.f335780a = t0Var;
    }

    @Override // od5.a
    public void a(int i16, String str) {
        t0 t0Var = this.f335780a;
        gd5.h.f("Soter.TaskPrepareAuthKey", "soter: auth key %s generate failed. errcode: %d, errmsg: %s", t0Var.f335787c, Integer.valueOf(i16), str);
        t0Var.h(t0Var.f335787c, 0);
        t0Var.b(new ld5.c(i16, str));
    }

    @Override // od5.a
    public void onSuccess() {
        gd5.h.c("Soter.TaskPrepareAuthKey", "soter: auth key generate successfully. start upload", new Object[0]);
        t0 t0Var = this.f335780a;
        if (t0Var.f335789e != null) {
            t0Var.h(t0Var.f335787c, 2);
        } else {
            t0Var.h(t0Var.f335787c, 0);
        }
        gd5.r rVarE = dd5.a.e(t0Var.f335787c);
        if (rVarE == null) {
            gd5.h.b("Soter.TaskPrepareAuthKey", "soter: auth key model is null even after generation. fatal error", new Object[0]);
            dd5.a.s(t0Var.f335787c, false);
            t0Var.b(new ld5.c(1006, "auth key model is null even after generation."));
            return;
        }
        pd5.e eVar = t0Var.f335789e;
        if (eVar == null) {
            gd5.h.a("Soter.TaskPrepareAuthKey", "soter: not provide network wrapper instance. please check if it is what you want. we treat it as normal", new Object[0]);
            t0Var.b(new ld5.c(0, "treat as normal because you do not provide the net wrapper", rVarE));
        } else {
            eVar.k(new pd5.c(rVarE.f237630g, rVarE.f237628e));
            eVar.D(new s0(t0Var, rVarE));
            eVar.z();
        }
    }
}
