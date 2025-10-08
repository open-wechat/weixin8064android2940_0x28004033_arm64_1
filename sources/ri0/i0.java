package ri0;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f346169f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, int i16, int i17) {
        super(0);
        this.f346167d = j0Var;
        this.f346168e = i16;
        this.f346169f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f346167d.f346182p;
        if (j1Var != null) {
            j1Var.u(this.f346168e, this.f346169f);
        }
        return oh5.f0.f319900a;
    }
}
