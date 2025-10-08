package ba2;

/* loaded from: classes3.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f13757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f13758e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(di5.l lVar, j1 j1Var) {
        super(1);
        this.f13757d = lVar;
        this.f13758e = j1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f13757d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (zBooleanValue) {
            this.f13758e.a();
        }
        return oh5.f0.f319900a;
    }
}
