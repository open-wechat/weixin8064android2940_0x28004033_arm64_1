package r23;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o f341563d;

    /* renamed from: e */
    public final /* synthetic */ String f341564e;

    /* renamed from: f */
    public final /* synthetic */ String f341565f;

    /* renamed from: g */
    public final /* synthetic */ String f341566g;

    /* renamed from: h */
    public final /* synthetic */ String f341567h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(o oVar, String str, String str2, String str3, String str4) {
        super(0);
        this.f341563d = oVar;
        this.f341564e = str;
        this.f341565f = str2;
        this.f341566g = str3;
        this.f341567h = str4;
    }

    @Override // di5.a
    public Object invoke() {
        String strY8 = this.f341563d.f341638d.Y8(this.f341564e, this.f341565f, this.f341566g, this.f341567h);
        kotlin.jvm.internal.o.f(strY8, "invokeSync(...)");
        return strY8;
    }
}
