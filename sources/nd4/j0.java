package nd4;

/* loaded from: classes13.dex */
public final class j0 implements fd4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f310433a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f310434b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f310435c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f310436d;

    public j0(m0 m0Var, String str, boolean z16, boolean z17) {
        this.f310433a = m0Var;
        this.f310434b = str;
        this.f310435c = z16;
        this.f310436d = z17;
    }

    @Override // fd4.a
    public void onDone() {
        m0 m0Var = this.f310433a;
        o0 o0Var = m0Var.f310465m;
        if (o0Var != null) {
            Integer numValueOf = o0Var != null ? Integer.valueOf(o0Var.f310485a) : null;
            kotlin.jvm.internal.o.d(numValueOf);
            if (n0.e(numValueOf.intValue())) {
                m0Var.e(this.f310434b, this.f310435c, this.f310436d);
            }
        }
    }
}
