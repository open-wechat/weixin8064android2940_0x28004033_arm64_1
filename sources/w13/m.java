package w13;

import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import java.util.Random;

/* loaded from: classes13.dex */
public class m implements fy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388372a;

    public m(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388372a = luckyMoneyF2FQRCodeUI;
    }

    @Override // fy0.f
    public gy0.b a(Random random) {
        int iNextInt = random.nextInt(100);
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388372a;
        if (iNextInt < 16) {
            if (luckyMoneyF2FQRCodeUI.f136404l1 == null) {
                luckyMoneyF2FQRCodeUI.f136404l1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c_1, 36);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136404l1);
        }
        if (iNextInt < 33) {
            if (luckyMoneyF2FQRCodeUI.f136410p1 == null) {
                luckyMoneyF2FQRCodeUI.f136410p1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c_2, 36);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136410p1);
        }
        if (iNextInt < 50) {
            if (luckyMoneyF2FQRCodeUI.f136412q1 == null) {
                luckyMoneyF2FQRCodeUI.f136412q1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c_3, 36);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136412q1);
        }
        if (iNextInt < 70) {
            if (luckyMoneyF2FQRCodeUI.f136409p0 == null) {
                luckyMoneyF2FQRCodeUI.f136409p0 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c9w, 36);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136409p0);
        }
        if (iNextInt < 90) {
            if (luckyMoneyF2FQRCodeUI.f136426x0 == null) {
                luckyMoneyF2FQRCodeUI.f136426x0 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c9x, 36);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136426x0);
        }
        if (luckyMoneyF2FQRCodeUI.f136429y0 == null) {
            luckyMoneyF2FQRCodeUI.f136429y0 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c9y, 36);
        }
        return new gy0.a(luckyMoneyF2FQRCodeUI.f136429y0);
    }
}
