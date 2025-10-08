package qb2;

/* loaded from: classes.dex */
public final class o8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f334742f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(int i16, int i17, long j16) {
        super(0);
        this.f334740d = i16;
        this.f334741e = i17;
        this.f334742f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "errCode:" + this.f334740d + " errType:" + this.f334741e + " liveId:" + this.f334742f;
    }
}
