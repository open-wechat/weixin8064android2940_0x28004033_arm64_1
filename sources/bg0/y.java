package bg0;

/* loaded from: classes9.dex */
public class y implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15383a;

    public y(a0 a0Var, String str) {
        this.f15383a = str;
    }

    @Override // uf0.b
    public Object getData() {
        boolean zMa;
        xr2.l0 l0Var = (xr2.l0) ((vr2.e) bv4.n0.c(vr2.e.class));
        l0Var.getClass();
        String username = this.f15383a;
        kotlin.jvm.internal.o.g(username, "username");
        try {
            zMa = l0Var.ma(username.concat("@wxcontact"));
        } catch (Exception unused) {
            zMa = false;
        }
        return Boolean.valueOf(zMa);
    }
}
