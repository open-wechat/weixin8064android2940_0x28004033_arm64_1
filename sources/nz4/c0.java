package nz4;

/* loaded from: classes13.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f315642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f315643e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f315644f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(long j16, long j17, i0 i0Var) {
        super(0);
        this.f315642d = j16;
        this.f315643e = j17;
        this.f315644f = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ft4.f fVarD3;
        long j16 = this.f315642d;
        long j17 = this.f315643e;
        float f16 = j16 == 0 ? 0.0f : (j17 * 100) / j16;
        i0 i0Var = this.f315644f;
        if (j17 < j16 && i0Var.O3().r().getVisibility() != 0 && (fVarD3 = i0Var.D3()) != null) {
            fVarD3.v(new jy4.w(true));
        }
        i0Var.O3().r().setProgress((int) f16);
        return oh5.f0.f319900a;
    }
}
