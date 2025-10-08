package r13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j85;

/* loaded from: classes10.dex */
public class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f341486a;

    public g(k kVar) {
        this.f341486a = kVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        k kVar = this.f341486a;
        if (i16 == 0 && fVar.f66521b == 0) {
            m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "CgiReceiveWxaHB succeed, wxahb_status = [%d],receive_status = [%d],sendId = [%s]", Integer.valueOf(((j85) fVar.f66523d).f402169d), Integer.valueOf(((j85) fVar.f66523d).f402175m), kVar.f341492c);
            j85 j85Var = (j85) fVar.f66523d;
            if (j85Var.f402169d != 1 && (gVar = j85Var.f402173h) != null) {
                kVar.f341493d = gVar.g();
            }
            j85 j85Var2 = (j85) fVar.f66523d;
            int i17 = j85Var2.f402169d;
            kVar.f341496g = i17;
            b bVar = kVar.f341490a;
            if (bVar == null) {
                m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "CgiReceiveWxaHB succeed but ui == null", null);
            } else {
                int i18 = j85Var2.f402176n;
                if ((i18 == 1 && j85Var2.f402177o == 0) || j85Var2.f402175m == 2) {
                    m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onLuckyMoneyReceived shouldSkipToDetailUI", null);
                    kVar.b();
                } else if (i17 == 1) {
                    String str = j85Var2.f402171f;
                    String str2 = j85Var2.f402172g;
                    String str3 = j85Var2.f402179q;
                    boolean z16 = i18 == 1;
                    boolean z17 = j85Var2.f402177o == 1;
                    WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI = (WxaLuckyMoneyReceiveUI) bVar;
                    wxaLuckyMoneyReceiveUI.f136379i = i17;
                    wxaLuckyMoneyReceiveUI.f136380m = 1;
                    wxaLuckyMoneyReceiveUI.R6();
                    z4.b(wxaLuckyMoneyReceiveUI.f136382o, str2, null);
                    z4.E(wxaLuckyMoneyReceiveUI.getContext(), wxaLuckyMoneyReceiveUI.f136383p, str);
                    wxaLuckyMoneyReceiveUI.Q6(null, str3);
                    wxaLuckyMoneyReceiveUI.f136386s.setOnClickListener(null);
                    wxaLuckyMoneyReceiveUI.f136386s.setVisibility(8);
                    wxaLuckyMoneyReceiveUI.f136387t.setVisibility(8);
                    wxaLuckyMoneyReceiveUI.O6(z16, z17);
                    wxaLuckyMoneyReceiveUI.P6();
                } else if (i17 == 0) {
                    String str4 = j85Var2.f402171f;
                    String str5 = j85Var2.f402172g;
                    String str6 = j85Var2.f402178p;
                    String str7 = j85Var2.f402170e;
                    boolean z18 = i18 == 1;
                    boolean z19 = j85Var2.f402177o == 1;
                    WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI2 = (WxaLuckyMoneyReceiveUI) bVar;
                    wxaLuckyMoneyReceiveUI2.R6();
                    z4.b(wxaLuckyMoneyReceiveUI2.f136382o, str5, null);
                    z4.E(wxaLuckyMoneyReceiveUI2.getContext(), wxaLuckyMoneyReceiveUI2.f136383p, str4);
                    wxaLuckyMoneyReceiveUI2.Q6(str6, str7);
                    wxaLuckyMoneyReceiveUI2.f136386s.setOnClickListener(new c(wxaLuckyMoneyReceiveUI2));
                    wxaLuckyMoneyReceiveUI2.f136386s.setVisibility(0);
                    wxaLuckyMoneyReceiveUI2.O6(z18, z19);
                    wxaLuckyMoneyReceiveUI2.P6();
                } else {
                    m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "back.resp.wxahb_status is invalid.resp. wxahb_status = [%d] receive_status = [%d] hb_type = [%d]", Integer.valueOf(i17), Integer.valueOf(j85Var2.f402175m), Integer.valueOf(j85Var2.f402177o));
                }
            }
        } else {
            m2.e("MicroMsg.WxaReceiveLuckyMoneyLogic", "CgiReceiveWxaHB failed [%d, %d, %s]", Integer.valueOf(i16), Integer.valueOf(fVar.f66521b), fVar.f66522c);
            kVar.a(new Intent().putExtra("result_error_code", -1).putExtra("result_error_msg", "fail:system error {{service error Receive errType = " + fVar.f66520a + ",errCode" + fVar.f66521b + "}}"));
        }
        return null;
    }
}
