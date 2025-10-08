package qb2;

/* loaded from: classes.dex */
public final class p8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f334785f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(int i16, int i17, long j16) {
        super(0);
        this.f334783d = i16;
        this.f334784e = i17;
        this.f334785f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "errCode:" + this.f334783d + " errType:" + this.f334784e + " liveId:" + this.f334785f;
    }
}
