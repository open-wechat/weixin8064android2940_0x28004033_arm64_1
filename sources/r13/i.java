package r13;

import android.content.Intent;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.WxaLuckyMoneyBaseUI;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.receive.WxaLuckyMoneyReceiveUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class i implements o13.d {

    /* renamed from: a */
    public final /* synthetic */ k f341488a;

    public i(k kVar) {
        this.f341488a = kVar;
    }

    @Override // o13.d
    public void a(int i16, Intent intent) {
        k kVar = this.f341488a;
        if (i16 != -1) {
            kVar.a(intent);
            return;
        }
        b bVar = kVar.f341490a;
        if (bVar == null) {
            m2.e("MicroMsg.WxaReceiveLuckyMoneyLogic", "WxaGetLuckyMoneyLogic.succeed ui == null", null);
            return;
        }
        ((WxaLuckyMoneyReceiveUI) bVar).R6();
        WxaLuckyMoneyBaseUI wxaLuckyMoneyBaseUI = (WxaLuckyMoneyBaseUI) kVar.f341490a;
        wxaLuckyMoneyBaseUI.setResult(-1, new Intent());
        wxaLuckyMoneyBaseUI.finish();
    }
}
