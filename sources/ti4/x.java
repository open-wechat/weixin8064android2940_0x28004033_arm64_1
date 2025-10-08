package ti4;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f364842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f364843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f364844f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar, String str, boolean z16) {
        super(0);
        this.f364842d = yVar;
        this.f364843e = str;
        this.f364844f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        n nVarO = this.f364842d.o();
        if (nVarO != null) {
            String query = this.f364843e;
            kotlin.jvm.internal.o.f(query, "$query");
            nVarO.D4(query, this.f364844f);
        }
        return oh5.f0.f319900a;
    }
}
