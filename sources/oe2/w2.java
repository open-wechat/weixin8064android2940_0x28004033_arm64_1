package oe2;

/* loaded from: classes15.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p3 f319148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(p3 p3Var) {
        super(0);
        this.f319148d = p3Var;
    }

    @Override // di5.a
    public Object invoke() {
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        p3 p3Var = this.f319148d;
        fVar.f270472f = ((Number) ((oh5.n) p3Var.f319060l1).getValue()).intValue();
        fVar.f270471e = ((Number) ((oh5.n) p3Var.f319077y0).getValue()).intValue();
        return fVar.a();
    }
}
