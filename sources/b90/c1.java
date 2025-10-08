package b90;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes6.dex */
public class c1 implements tf1.l {
    @Override // tf1.l
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        m2.j("MicroMsg.PSIR", "[+] type 1 report triggered, autoauth: %s", Boolean.valueOf(z16));
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).h(new a90.o(), "SIRWorker");
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new a90.n(540999680), "SIRWorker");
        }
        xc3.r rVar = xc3.r.INSTANCE;
        String strUe = rVar.ue("ce_login_id");
        if (TextUtils.isEmpty(strUe) || z16) {
            return;
        }
        rVar.Q1(strUe, 2);
    }

    @Override // tf1.l
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
        m2.j("MicroMsg.PSIR", "[+] type 2 report triggered.", null);
        ((rd5.t0) rd5.t0.f344539d).h(new a90.n(540999681), "SIRWorker");
        xc3.r rVar = xc3.r.INSTANCE;
        String strUe = rVar.ue("ce_reg");
        if (TextUtils.isEmpty(strUe)) {
            return;
        }
        rVar.Q1(strUe, 1);
    }
}
