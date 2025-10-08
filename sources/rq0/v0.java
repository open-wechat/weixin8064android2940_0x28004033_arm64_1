package rq0;

/* loaded from: classes.dex */
public final class v0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f348398d;

    public v0(o1 o1Var, di5.l result) {
        kotlin.jvm.internal.o.g(result, "result");
        this.f348398d = result;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        di5.l lVar = this.f348398d;
        if (z16) {
            lVar.invoke(new oh5.l(Float.valueOf(f17), Float.valueOf(f16)));
            return true;
        }
        lVar.invoke(null);
        return true;
    }
}
