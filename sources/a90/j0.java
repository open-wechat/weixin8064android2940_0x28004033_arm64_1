package a90;

import com.tencent.mm.network.AccInfo;
import com.tencent.mm.network.g1;
import com.tencent.mm.network.u2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes8.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1717e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1718f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p0 f1719g;

    public j0(p0 p0Var, ArrayList arrayList, int i16, int i17) {
        this.f1719g = p0Var;
        this.f1716d = arrayList;
        this.f1717e = i16;
        this.f1718f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        AccInfo accInfo;
        try {
            if (a3.s()) {
                g1 g1VarC = u2.c();
                if (g1VarC == null || (accInfo = g1VarC.f67861n) == null || !accInfo.isLogin()) {
                    return;
                }
            } else if (!j1.a()) {
                return;
            }
            ArrayList arrayList = this.f1716d;
            if (arrayList == null) {
                return;
            }
            byte[] bArrEg = xc3.r.INSTANCE.eg(this.f1717e, arrayList, this.f1718f);
            if (bArrEg == null) {
                m2.e("MicroMsg.SecInfoReporterImpl", "evafr is null", null);
                return;
            }
            hs6 hs6Var = new hs6();
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrEg);
            hs6Var.f401024z = nh5Var;
            this.f1719g.da(540999716, hs6Var.toByteArray(), false);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SecInfoReporterImpl", "[+] report vafr error: " + th6, null);
        }
    }
}
