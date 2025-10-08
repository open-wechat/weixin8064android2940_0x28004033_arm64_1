package ke;

/* loaded from: classes12.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f288640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f288641e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(w wVar, l0 l0Var) {
        super(1);
        this.f288640d = wVar;
        this.f288641e = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w wVar = this.f288640d;
        l0 l0Var = this.f288641e;
        if (l0Var == null) {
            wVar.getClass();
        } else {
            wVar.f288717i.remove(l0Var);
        }
        return oh5.f0.f319900a;
    }
}
