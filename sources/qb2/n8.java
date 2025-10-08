package qb2;

/* loaded from: classes.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f334671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f334673f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f334674g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(boolean z16, int i16, int i17, long j16) {
        super(0);
        this.f334671d = z16;
        this.f334672e = i16;
        this.f334673f = i17;
        this.f334674g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "isAnchor:" + this.f334671d + " errCode:" + this.f334672e + " errType:" + this.f334673f + " liveId:" + this.f334674g;
    }
}
