package tk4;

/* loaded from: classes13.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365299d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(z0 z0Var) {
        super(0);
        this.f365299d = z0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m71.e eVar;
        z0 z0Var = this.f365299d;
        ho4.j0 j0Var = z0Var.Z;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        ho4.j0 j0VarIg = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.h.f263797c, new i0(z0Var));
        z0Var.Z = j0VarIg;
        if (!z0Var.f365329y0 && (eVar = z0Var.f365315n) != null) {
            eVar.setMute(!(j0VarIg != null && ((io4.e) j0VarIg).f271784c));
        }
        return oh5.f0.f319900a;
    }
}
