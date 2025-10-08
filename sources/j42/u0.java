package j42;

/* loaded from: classes.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f276639d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f276640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(String str, long j16) {
        super(0);
        this.f276639d = str;
        this.f276640e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        return "tag=" + this.f276639d + " feedId=" + ah0.v.t(this.f276640e);
    }
}
