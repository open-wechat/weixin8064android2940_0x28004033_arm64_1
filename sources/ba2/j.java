package ba2;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f13766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f13767e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(di5.l lVar, n nVar) {
        super(1);
        this.f13766d = lVar;
        this.f13767e = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f13766d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        if (zBooleanValue) {
            this.f13767e.a();
        }
        return oh5.f0.f319900a;
    }
}
