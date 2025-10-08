package b25;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f11392d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l43.k f11393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(h0 h0Var, l43.k kVar) {
        super(1);
        this.f11392d = h0Var;
        this.f11393e = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        h0 h0Var = this.f11392d;
        l43.k kVar = this.f11393e;
        t43.e eVar = t43.e.f361422g;
        t43.i.N3(h0Var, kVar, eVar, new t43.f(eVar, null, 0, fFloatValue, 6, null), null, null, 12, null);
        return oh5.f0.f319900a;
    }
}
