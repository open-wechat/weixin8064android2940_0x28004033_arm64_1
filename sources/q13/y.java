package q13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hf5;

/* loaded from: classes10.dex */
public class y implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ a0 f332297a;

    public y(a0 a0Var) {
        this.f332297a = a0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        a0 a0Var = this.f332297a;
        if (i16 == 0 && fVar.f66521b == 0) {
            hf5 hf5Var = (hf5) fVar.f66523d;
            a0Var.f332250f = hf5Var;
            if (hf5Var == null) {
                a0Var.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error Request resp is nil}}"));
                m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "CgiRequestWxaHB fail. [%d, %d, %s]", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
                a0Var.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error Request errType = " + fVar.f66520a + ",errCode" + fVar.f66521b + "}}"));
            } else if (hf5Var.f400770h != 0 || hf5Var.f400766d.equalsIgnoreCase("")) {
                hf5 hf5Var2 = a0Var.f332250f;
                m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "CgiRequestWxaHB fail.  sendid = [%s] reqkey = [%s] wxahb_status = [%d]", hf5Var2.f400767e, hf5Var2.f400766d, Integer.valueOf(hf5Var2.f400770h));
                a0Var.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error Request errStatus = " + a0Var.f332250f.f400770h + ",errMsg" + a0Var.f332250f.f400771i + "}}"));
            } else {
                hf5 hf5Var3 = (hf5) fVar.f66523d;
                m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "CgiRequestWxaHB succeed sendid = [%s] reqkey = [%s]", hf5Var3.f400767e, hf5Var3.f400766d);
                String str = a0Var.f332250f.f400766d;
                c cVar = a0Var.f332248d;
                if (cVar == null) {
                    m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "doWalletPay() called with: ui == null", null);
                } else {
                    WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = (WxaLuckyMoneyPrepareUI) cVar;
                    wxaLuckyMoneyPrepareUI.mmSetOnActivityResultCallback(a0Var);
                    PayInfo payInfo = new PayInfo();
                    payInfo.f181654m = str;
                    payInfo.f181649e = 37;
                    payInfo.f181651g = 50;
                    mq4.z.e(wxaLuckyMoneyPrepareUI, payInfo, a0Var.f332252h);
                }
            }
        } else {
            m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "CgiRequestWxaHB fail. [%d, %d, %s]", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
            a0Var.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error Request errType = " + fVar.f66520a + ",errCode" + fVar.f66521b + "}}"));
        }
        return null;
    }
}
