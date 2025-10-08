package w0;

/* loaded from: classes12.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f387865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f387866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m3 f387867f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(kotlinx.coroutines.x0 x0Var, boolean z16, m3 m3Var) {
        super(2);
        this.f387865d = x0Var;
        this.f387866e = z16;
        this.f387867f = m3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        kotlinx.coroutines.l.d(this.f387865d, null, null, new c3(this.f387866e, this.f387867f, ((Number) obj2).floatValue(), fFloatValue, null), 3, null);
        return Boolean.TRUE;
    }
}
