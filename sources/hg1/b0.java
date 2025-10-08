package hg1;

/* loaded from: classes14.dex */
public class b0 implements ag1.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f261324a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f261325b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f261326c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f261327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f261328e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f261329f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f261330g;

    public b0(f0 f0Var, e0 e0Var, String str, d0 d0Var, byte[] bArr, byte[] bArr2, int i16) {
        this.f261324a = f0Var;
        this.f261325b = e0Var;
        this.f261326c = str;
        this.f261327d = d0Var;
        this.f261328e = bArr;
        this.f261329f = bArr2;
        this.f261330g = i16;
    }

    @Override // ag1.z
    public void a(Object obj) {
        ((ag1.e0) this.f261324a).a((a0) obj);
    }

    @Override // ag1.z
    public Object run() {
        return new a0(this.f261325b, this.f261326c, this.f261327d, this.f261328e, this.f261329f, this.f261330g, null);
    }
}
