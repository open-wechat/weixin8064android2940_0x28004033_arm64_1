package vd4;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f381049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lm0.c f381050e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, lm0.c cVar) {
        super(0);
        this.f381049d = oVar;
        this.f381050e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f381049d;
        r1 r1Var = oVar.f381071l;
        lm0.c texture = this.f381050e;
        if (r1Var != null) {
            kotlin.jvm.internal.o.g(texture, "texture");
            r1Var.D = texture;
            r1Var.C = texture.f298746e;
            r1 r1Var2 = oVar.f381071l;
            if (r1Var2 != null) {
                r1Var2.w(oVar.f381074o, oVar.f381073n);
            }
        } else {
            oVar.f381072m = texture;
        }
        return oh5.f0.f319900a;
    }
}
