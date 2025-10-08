package cp0;

/* loaded from: classes12.dex */
public final class m6 implements qr0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q6 f204923a;

    public m6(q6 q6Var) {
        this.f204923a = q6Var;
    }

    @Override // qr0.b
    public void a(double d16, qr0.s source) {
        kotlin.jvm.internal.o.g(source, "source");
        q6 q6Var = this.f204923a;
        q6Var.i4().invalidate();
        if (source == qr0.s.f339234d) {
            return;
        }
        boolean z16 = source == qr0.s.f339236f;
        q6 q6Var2 = this.f204923a;
        d05.e.launchUI$default(q6Var2, null, null, new l6(q6Var2, z16, null), 3, null);
        q6.e4(q6Var);
        j5 j5Var = (j5) q6Var.f65158w;
        if (j5Var != null) {
            j5Var.J();
        }
    }
}
