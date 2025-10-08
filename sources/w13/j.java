package w13;

import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.bc;
import yy0.j1;

/* loaded from: classes13.dex */
public class j implements bc {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388366d;

    public j(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388366d = luckyMoneyF2FQRCodeUI;
    }

    @Override // nt0.bc
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        Map mapC = da.c(j1.g(p0Var.f66635a.f395287h), "sysmsg", null);
        if (mapC != null) {
            String str = (String) mapC.get(".sysmsg.sendId");
            String str2 = (String) mapC.get(".sysmsg.username");
            String str3 = (String) mapC.get(".sysmsg.amount");
            String str4 = (String) mapC.get(".sysmsg.receiveId");
            int iO = x8.O((String) mapC.get(".sysmsg.islucky"), 0);
            LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388366d;
            if (iO > 0) {
                luckyMoneyF2FQRCodeUI.M = str2;
            }
            if (x8.N0(str, str2, str3)) {
                return;
            }
            luckyMoneyF2FQRCodeUI.runOnUiThread(new b(this, str4, str2, str3));
        }
    }

    @Override // nt0.bc
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
