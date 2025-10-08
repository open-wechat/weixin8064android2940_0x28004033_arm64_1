package wk5;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f393308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CharSequence f393309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f393310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, CharSequence charSequence, int i16) {
        super(0);
        this.f393308d = tVar;
        this.f393309e = charSequence;
        this.f393310f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f393308d.a(this.f393309e, this.f393310f);
    }
}
