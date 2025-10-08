package w13;

import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.f2f.ui.LuckyMoneyF2FQRCodeUI;
import java.util.Random;

/* loaded from: classes13.dex */
public class n implements fy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyF2FQRCodeUI f388376a;

    public n(LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI) {
        this.f388376a = luckyMoneyF2FQRCodeUI;
    }

    @Override // fy0.f
    public gy0.b a(Random random) {
        int iNextInt = random.nextInt(100);
        LuckyMoneyF2FQRCodeUI luckyMoneyF2FQRCodeUI = this.f388376a;
        if (iNextInt < 10) {
            if (luckyMoneyF2FQRCodeUI.f136420u1 == null) {
                luckyMoneyF2FQRCodeUI.f136420u1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c_1, 32);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136420u1);
        }
        if (iNextInt < 20) {
            if (luckyMoneyF2FQRCodeUI.f136422v1 == null) {
                luckyMoneyF2FQRCodeUI.f136422v1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c_2, 32);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136422v1);
        }
        if (iNextInt < 30) {
            if (luckyMoneyF2FQRCodeUI.f136424w1 == null) {
                luckyMoneyF2FQRCodeUI.f136424w1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c_3, 32);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136424w1);
        }
        if (iNextInt < 50) {
            if (luckyMoneyF2FQRCodeUI.f136414r1 == null) {
                luckyMoneyF2FQRCodeUI.f136414r1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c9w, 32);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136414r1);
        }
        if (iNextInt < 75) {
            if (luckyMoneyF2FQRCodeUI.f136416s1 == null) {
                luckyMoneyF2FQRCodeUI.f136416s1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c9x, 32);
            }
            return new gy0.a(luckyMoneyF2FQRCodeUI.f136416s1);
        }
        if (luckyMoneyF2FQRCodeUI.f136418t1 == null) {
            luckyMoneyF2FQRCodeUI.f136418t1 = LuckyMoneyF2FQRCodeUI.M6(luckyMoneyF2FQRCodeUI, R.drawable.c9y, 32);
        }
        return new gy0.a(luckyMoneyF2FQRCodeUI.f136418t1);
    }
}
