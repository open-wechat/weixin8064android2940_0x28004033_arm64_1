package wd2;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ wi0.a f390915d;

    /* renamed from: e */
    public final /* synthetic */ k f390916e;

    /* renamed from: f */
    public final /* synthetic */ d15.v f390917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(wi0.a aVar, k kVar, d15.v vVar) {
        super(0);
        this.f390915d = aVar;
        this.f390916e = kVar;
        this.f390917f = vVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f390916e;
        wi0.a aVar = this.f390915d;
        aVar.post(new i(kVar, aVar, this.f390917f));
        return oh5.f0.f319900a;
    }
}
