package qb2;

/* loaded from: classes.dex */
public final class l8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334594e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f334595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(int i16, int i17, long j16) {
        super(0);
        this.f334593d = i16;
        this.f334594e = i17;
        this.f334595f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "errCode:" + this.f334593d + " errType:" + this.f334594e + " liveId:" + this.f334595f;
    }
}
