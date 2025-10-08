package d35;

/* loaded from: classes.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f207950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(s3 s3Var) {
        super(0);
        this.f207950d = s3Var;
    }

    @Override // di5.a
    public Object invoke() {
        x25.l0 l0Var;
        s3 s3Var = this.f207950d;
        ft4.f fVarD3 = s3Var.D3();
        if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
            boolean z16 = l0Var.f419615t;
            String str = l0Var.f419618w;
            if (str == null) {
                str = "";
            }
            s3.J3(s3Var, z16, str);
        }
        return oh5.f0.f319900a;
    }
}
