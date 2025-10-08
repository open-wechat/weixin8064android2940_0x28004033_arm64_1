package r51;

/* loaded from: classes11.dex */
public class q0 implements cd1.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f342298d;

    public q0(n1 n1Var) {
        this.f342298d = n1Var;
    }

    @Override // cd1.b
    public void j(int i16, String str, cd1.a aVar) {
        n1 n1Var = this.f342298d;
        n1Var.B = false;
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Map.DefaultTencentMapView", "errCode:%d, errStr:%s", Integer.valueOf(i16), str);
            return;
        }
        double d16 = aVar.f22952a;
        if (!ue.u.b(com.tencent.mm.sdk.platformtools.a3.f181960a, null, "android.permission.ACCESS_FINE_LOCATION")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Map.DefaultTencentMapView", "refresh location fail, no perrmission", null);
        } else if ((n1Var.X || n1Var.A) && !n1Var.f342202f) {
            zc1.k0.b(new p0(this, aVar));
        }
    }
}
