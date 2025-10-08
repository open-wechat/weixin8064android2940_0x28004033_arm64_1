package r13;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sb;

/* loaded from: classes10.dex */
public class c extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyReceiveUI f341482e;

    public c(WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI) {
        this.f341482e = wxaLuckyMoneyReceiveUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        WxaLuckyMoneyReceiveUI wxaLuckyMoneyReceiveUI = this.f341482e;
        wxaLuckyMoneyReceiveUI.f136386s.setVisibility(8);
        z4.G(wxaLuckyMoneyReceiveUI.f136387t, 0);
        a aVar = wxaLuckyMoneyReceiveUI.f136381n;
        if (aVar != null) {
            k kVar = (k) aVar;
            int i16 = kVar.f341496g;
            if (i16 != 0) {
                m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "onOpenBtnClick return state = %d", Integer.valueOf(i16));
            } else if (kVar.f341490a == null) {
                m2.j("MicroMsg.WxaReceiveLuckyMoneyLogic", "openLuckyMoney ui == null", null);
            } else {
                new n13.c(kVar.f341491b, kVar.f341492c, kVar.f341493d).a(new h(kVar));
            }
        }
    }
}
