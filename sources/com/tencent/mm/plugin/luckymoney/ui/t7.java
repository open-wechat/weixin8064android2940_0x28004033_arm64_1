package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;
import java.util.Random;

/* loaded from: classes10.dex */
public final class t7 implements fy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138828a;

    public t7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138828a = luckyMoneyNewDetailUI;
    }

    @Override // fy0.f
    public final gy0.b a(Random random) {
        int iNextInt = random.nextInt(8);
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138828a;
        switch (iNextInt) {
            case 0:
                if (luckyMoneyNewDetailUI.E2 == null) {
                    luckyMoneyNewDetailUI.E2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c_1);
                }
                return new gy0.a(luckyMoneyNewDetailUI.E2);
            case 1:
                if (luckyMoneyNewDetailUI.F2 == null) {
                    luckyMoneyNewDetailUI.F2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c_2);
                }
                return new gy0.a(luckyMoneyNewDetailUI.F2);
            case 2:
                if (luckyMoneyNewDetailUI.G2 == null) {
                    luckyMoneyNewDetailUI.G2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c_3);
                }
                return new gy0.a(luckyMoneyNewDetailUI.G2);
            case 3:
                if (luckyMoneyNewDetailUI.f137547z2 == null) {
                    luckyMoneyNewDetailUI.f137547z2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c9w);
                }
                return new gy0.a(luckyMoneyNewDetailUI.f137547z2);
            case 4:
                if (luckyMoneyNewDetailUI.A2 == null) {
                    luckyMoneyNewDetailUI.A2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c9x);
                }
                return new gy0.a(luckyMoneyNewDetailUI.A2);
            case 5:
                if (luckyMoneyNewDetailUI.B2 == null) {
                    luckyMoneyNewDetailUI.B2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c9y);
                }
                return new gy0.a(luckyMoneyNewDetailUI.B2);
            case 6:
                if (luckyMoneyNewDetailUI.C2 == null) {
                    luckyMoneyNewDetailUI.C2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c9z);
                }
                return new gy0.a(luckyMoneyNewDetailUI.C2);
            case 7:
                if (luckyMoneyNewDetailUI.D2 == null) {
                    luckyMoneyNewDetailUI.D2 = LuckyMoneyNewDetailUI.M6(luckyMoneyNewDetailUI, R.drawable.c_0);
                }
                return new gy0.a(luckyMoneyNewDetailUI.D2);
            default:
                return null;
        }
    }
}
