package cp0;

/* loaded from: classes12.dex */
public final class k6 implements qr0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q6 f204890a;

    public k6(q6 q6Var) {
        this.f204890a = q6Var;
    }

    @Override // qr0.a
    public void a(int i16) {
        if (i16 != 0) {
            if (i16 != 1) {
                return;
            }
            q6 q6Var = this.f204890a;
            d05.e.launchUI$default(q6Var, null, null, new j6(q6Var, null), 3, null);
            return;
        }
        q6 q6Var2 = this.f204890a;
        q6.e4(q6Var2);
        j5 j5Var = (j5) q6Var2.f65158w;
        if (j5Var != null) {
            j5Var.J();
        }
        q6 q6Var3 = this.f204890a;
        q6Var3.H = d05.e.launchUI$default(q6Var3, null, null, new i6(q6Var3, null), 3, null);
    }
}
