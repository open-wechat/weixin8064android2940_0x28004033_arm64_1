package xs0;

/* loaded from: classes6.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f427430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f427431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f427432f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(int i16, kotlin.jvm.internal.e0 e0Var, b2 b2Var) {
        super(2);
        this.f427430d = i16;
        this.f427431e = e0Var;
        this.f427432f = b2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        String source = (String) obj2;
        kotlin.jvm.internal.o.g(source, "source");
        float fMax = Math.max(0.0f, this.f427430d - fFloatValue);
        kotlin.jvm.internal.e0 e0Var = this.f427431e;
        boolean z16 = true;
        if (!(fMax == e0Var.f292774d)) {
            e0Var.f292774d = fMax;
            rs0.i iVar = (rs0.i) this.f427432f.A.getValue();
            iVar.f348899f = (int) fMax;
            if (iVar.f348901h <= 0 || (iVar.f348896c <= 0 && iVar.f348897d <= 0)) {
                z16 = false;
            }
            if (z16) {
                iVar.b();
            }
        }
        return oh5.f0.f319900a;
    }
}
