package b1;

/* loaded from: classes12.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.layout.r f10677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f10678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10679f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f10680g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(androidx.compose.foundation.lazy.layout.r rVar, long j16, int i16, int i17) {
        super(3);
        this.f10677d = rVar;
        this.f10678e = j16;
        this.f10679f = i16;
        this.f10680g = i17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        di5.l placement = (di5.l) obj3;
        kotlin.jvm.internal.o.g(placement, "placement");
        int i16 = iIntValue + this.f10679f;
        long j16 = this.f10678e;
        return ((androidx.compose.foundation.lazy.layout.s) this.f10677d).R(i3.d.e(j16, i16), i3.d.d(j16, iIntValue2 + this.f10680g), ph5.q0.f327432d, placement);
    }
}
