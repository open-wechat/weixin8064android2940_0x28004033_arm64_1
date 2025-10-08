package nz4;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f315723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f315724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f315725f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f315726g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar, String str, String str2, int i16) {
        super(0);
        this.f315723d = vVar;
        this.f315724e = str;
        this.f315725f = str2;
        this.f315726g = i16;
    }

    @Override // di5.a
    public Object invoke() {
        ft4.f fVarD3 = this.f315723d.D3();
        if (fVarD3 != null) {
            String str = this.f315724e;
            if (str == null) {
                str = "";
            }
            String str2 = this.f315725f;
            fVarD3.v(new jy4.l(str, str2 != null ? str2 : "", this.f315726g));
        }
        return oh5.f0.f319900a;
    }
}
