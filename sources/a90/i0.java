package a90;

import com.tencent.mm.network.AccInfo;
import com.tencent.mm.network.g1;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes8.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f1712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f1713e;

    public i0(p0 p0Var, byte[] bArr) {
        this.f1713e = p0Var;
        this.f1712d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        AccInfo accInfo;
        try {
            g1 g1VarC = u2.c();
            if (g1VarC != null && (accInfo = g1VarC.f67861n) != null && accInfo.isLogin()) {
                byte[] bArr = this.f1712d;
                if (bArr == null) {
                    m2.e("MicroMsg.SecInfoReporterImpl", "ari is null", null);
                    return;
                }
                byte[] bArrS2 = xc3.r.INSTANCE.S2(bArr);
                if (bArrS2 == null) {
                    m2.e("MicroMsg.SecInfoReporterImpl", "niarifo is null", null);
                    return;
                }
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrS2);
                hs6Var.f401022x = nh5Var;
                this.f1713e.da(540999714, hs6Var.toByteArray(), false);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[+] report niarifo error: " + th6, null);
        }
    }
}
