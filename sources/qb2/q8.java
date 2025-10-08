package qb2;

/* loaded from: classes.dex */
public final class q8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f334823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f334824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(int i16, long j16, long j17) {
        super(0);
        this.f334822d = i16;
        this.f334823e = j16;
        this.f334824f = j17;
    }

    @Override // di5.a
    public Object invoke() {
        return "errCode:" + this.f334822d + " roomId:" + this.f334823e + " liveId:" + this.f334824f;
    }
}
