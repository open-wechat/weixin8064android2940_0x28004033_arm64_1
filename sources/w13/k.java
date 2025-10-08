package w13;

import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;
import tw4.o4;

/* loaded from: classes10.dex */
public class k implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388368d;

    public k(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388368d = luckyMoneyF2FQRCodeUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388368d;
        if (x8.K0(luckyMoneyF2FQRCodeUI.T)) {
            g4Var.a(1, R.string.gkr);
        } else {
            g4Var.p(1, luckyMoneyF2FQRCodeUI.getString(R.string.gkr), luckyMoneyF2FQRCodeUI.T, 0);
        }
        g4Var.f(2, luckyMoneyF2FQRCodeUI.getString(R.string.gjn));
    }
}
