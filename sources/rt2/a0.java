package rt2;

/* loaded from: classes10.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f349415d;

    /* renamed from: e */
    public final /* synthetic */ float f349416e;

    /* renamed from: f */
    public final /* synthetic */ float f349417f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(h0 h0Var, float f16, float f17) {
        super(1);
        this.f349415d = h0Var;
        this.f349416e = f16;
        this.f349417f = f17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f349415d.P3().setTranslationY(this.f349416e + (((Number) obj).floatValue() * this.f349417f));
        return oh5.f0.f319900a;
    }
}
