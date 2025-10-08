package r13;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.gq4;
import wq4.k75;

/* loaded from: classes10.dex */
public class h implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f341487a;

    public h(k kVar) {
        this.f341487a = kVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        k kVar = this.f341487a;
        if (i16 == 0 && fVar.f66521b == 0) {
            m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "CgiOpenWxaHB success", null);
            gq4 gq4Var = (gq4) fVar.f66523d;
            int i17 = gq4Var.f400156d;
            if (i17 != 0) {
                m2.e("MicroMsg.WxaReceiveLuckyMoneyLogic", "CgiOpenWxaHB error wxahb_status = [%d] errorwording = [%s]", Integer.valueOf(i17), ((gq4) fVar.f66523d).f400175z);
                int i18 = ((gq4) fVar.f66523d).f400156d;
                kVar.getClass();
                if (i18 == 1) {
                    kVar.a(new Intent().putExtra("result_error_code", 20001).putExtra("result_error_msg", "fail:the red packet is expired"));
                } else if (i18 == 2) {
                    kVar.a(new Intent().putExtra("result_error_code", 20002).putExtra("result_error_msg", "fail:the red packet has been received completly"));
                } else if (i18 != 3) {
                    kVar.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{unknow open retun errCode:" + i18 + "}"));
                } else {
                    kVar.a(new Intent().putExtra("result_error_code", 20003).putExtra("result_error_msg", "fail:risk control"));
                }
            } else {
                b bVar = kVar.f341490a;
                if (bVar == null) {
                    m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "WxaGetLuckyMoneyLogic.CgiOpenWxaHB end. ui == null", null);
                } else {
                    kVar.f341494e = gq4Var;
                    WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI = (WxaLuckyMoneyReceiveUI) bVar;
                    wxaLuckyMoneyReceiveUI.f136386s.setVisibility(0);
                    z4.H(wxaLuckyMoneyReceiveUI.f136387t);
                    k75 k75Var = kVar.f341494e.f400174y;
                    if (k75Var != null) {
                        RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
                        kVar.f341495f = realnameGuideHelper;
                        String strValueOf = String.valueOf(k75Var.f402954d);
                        k75 k75Var2 = kVar.f341494e.f400174y;
                        realnameGuideHelper.d(strValueOf, k75Var2.f402955e, k75Var2.f402956f, k75Var2.f402957g, k75Var2.f402958h, 1003);
                        RealnameGuideHelper realnameGuideHelper2 = kVar.f341495f;
                        Bundle bundle = new Bundle();
                        bundle.putString("realname_verify_process_jump_activity", ".appbrand.ui.receive.WxaLuckyMoneyReceiveUI");
                        bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
                        WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI2 = (WxaLuckyMoneyReceiveUI) kVar.f341490a;
                        wxaLuckyMoneyReceiveUI2.getClass();
                        if (!realnameGuideHelper2.a(wxaLuckyMoneyReceiveUI2, bundle, new j(kVar), null)) {
                            kVar.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{launch realname fail}}"));
                        }
                    } else {
                        kVar.b();
                    }
                }
            }
        } else {
            m2.e("MicroMsg.WxaReceiveLuckyMoneyLogic", "CgiOpenWxaHB failed [%d, %d, %s]", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
            kVar.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error open errType = " + fVar.f66520a + ",errCode" + fVar.f66521b + "}}"));
        }
        return null;
    }
}
