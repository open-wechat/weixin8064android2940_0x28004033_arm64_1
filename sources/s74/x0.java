package s74;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xu0.k f353685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353686e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f353687f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(xu0.k kVar, String str, Object[] objArr) {
        super(0);
        this.f353685d = kVar;
        this.f353686e = str;
        this.f353687f = objArr;
    }

    @Override // di5.a
    public Object invoke() {
        xu0.k kVar = this.f353685d;
        if (kVar != null) {
            kVar.a(this.f353686e, null, null, this.f353687f);
        }
        return oh5.f0.f319900a;
    }
}
