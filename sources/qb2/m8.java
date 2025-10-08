package qb2;

/* loaded from: classes.dex */
public final class m8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334640d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334641e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f334642f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(int i16, int i17, long j16) {
        super(0);
        this.f334640d = i16;
        this.f334641e = i17;
        this.f334642f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "errCode:" + this.f334640d + " errType:" + this.f334641e + " liveId:" + this.f334642f;
    }
}
