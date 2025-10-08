package q2;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f332428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(0);
        this.f332428d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f332428d;
        x1.f fVar = oVar.f332447h;
        if (fVar != null) {
            x1.b params = oVar.f332448i;
            x1.g gVar = (x1.g) fVar;
            kotlin.jvm.internal.o.g(params, "params");
            x1.c cVar = gVar.f419338d;
            cVar.getClass();
            cVar.f419335d = params;
            cVar.f419336e = null;
            gVar.f419339e.invoke(cVar);
            if (cVar.f419336e == null) {
                throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?".toString());
            }
        }
        oVar.f332449m = false;
        return oh5.f0.f319900a;
    }
}
