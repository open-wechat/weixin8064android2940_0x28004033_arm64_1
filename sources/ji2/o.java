package ji2;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f280229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j16) {
        super(1);
        this.f280229d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((w) obj).f280247a.getLong(0) == this.f280229d);
    }
}
