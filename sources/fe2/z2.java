package fe2;

/* loaded from: classes.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228396e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228395d = l5Var;
        this.f228396e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        uc2.r rVar = this.f228395d.B;
        if (rVar != null) {
            return rVar;
        }
        td2.c cVar = this.f228396e;
        return new uc2.r(cVar, cVar);
    }
}
