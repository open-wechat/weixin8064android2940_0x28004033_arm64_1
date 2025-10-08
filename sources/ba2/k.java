package ba2;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f13785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f13786e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(di5.l lVar, n nVar) {
        super(1);
        this.f13785d = lVar;
        this.f13786e = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f13785d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (zBooleanValue) {
            this.f13786e.a();
        }
        return oh5.f0.f319900a;
    }
}
