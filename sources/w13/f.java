package w13;

import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;

/* loaded from: classes13.dex */
public class f implements u0 {

    /* renamed from: a */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388353a;

    public f(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388353a = luckyMoneyF2FQRCodeUI;
    }

    public void a(int i16, int i17) {
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388353a;
        if (i17 != 8) {
            luckyMoneyF2FQRCodeUI.I.a("select_card.m4a");
            return;
        }
        luckyMoneyF2FQRCodeUI.I.a("music" + (i16 + 1) + ".m4a");
    }

    public void b(int i16, int i17) {
        int i18 = LuckyMoneyF2FQRCodeUI.A1;
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388353a;
        luckyMoneyF2FQRCodeUI.O6();
        if (i17 == 8) {
            int[] iArr = luckyMoneyF2FQRCodeUI.W;
            iArr[5] = iArr[5] + 1;
        } else {
            luckyMoneyF2FQRCodeUI.I.a("select_card.m4a");
            int[] iArr2 = luckyMoneyF2FQRCodeUI.W;
            iArr2[3] = iArr2[3] + 1;
        }
    }
}
