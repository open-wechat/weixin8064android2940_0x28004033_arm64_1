package w0;

/* loaded from: classes12.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1.d0 f388001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f388002e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(y1.d0 d0Var, j1.u2 u2Var) {
        super(0);
        this.f388001d = d0Var;
        this.f388002e = u2Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f388001d.a();
        return Boolean.valueOf(v0.a(this.f388002e));
    }
}
