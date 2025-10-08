package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.R;
import java.util.Random;

/* loaded from: classes10.dex */
public class c2 implements fy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138122a;

    public c2(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138122a = luckyMoneyDetailUI;
    }

    @Override // fy0.f
    public gy0.b a(Random random) {
        int iNextInt = random.nextInt(8);
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138122a;
        switch (iNextInt) {
            case 0:
                if (luckyMoneyDetailUI.E2 == null) {
                    luckyMoneyDetailUI.E2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c_1);
                }
                return new gy0.a(luckyMoneyDetailUI.E2);
            case 1:
                if (luckyMoneyDetailUI.F2 == null) {
                    luckyMoneyDetailUI.F2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c_2);
                }
                return new gy0.a(luckyMoneyDetailUI.F2);
            case 2:
                if (luckyMoneyDetailUI.G2 == null) {
                    luckyMoneyDetailUI.G2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c_3);
                }
                return new gy0.a(luckyMoneyDetailUI.G2);
            case 3:
                if (luckyMoneyDetailUI.f137423z2 == null) {
                    luckyMoneyDetailUI.f137423z2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c9w);
                }
                return new gy0.a(luckyMoneyDetailUI.f137423z2);
            case 4:
                if (luckyMoneyDetailUI.A2 == null) {
                    luckyMoneyDetailUI.A2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c9x);
                }
                return new gy0.a(luckyMoneyDetailUI.A2);
            case 5:
                if (luckyMoneyDetailUI.B2 == null) {
                    luckyMoneyDetailUI.B2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c9y);
                }
                return new gy0.a(luckyMoneyDetailUI.B2);
            case 6:
                if (luckyMoneyDetailUI.C2 == null) {
                    luckyMoneyDetailUI.C2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c9z);
                }
                return new gy0.a(luckyMoneyDetailUI.C2);
            case 7:
                if (luckyMoneyDetailUI.D2 == null) {
                    luckyMoneyDetailUI.D2 = LuckyMoneyDetailUI.O6(luckyMoneyDetailUI, R.drawable.c_0);
                }
                return new gy0.a(luckyMoneyDetailUI.D2);
            default:
                return null;
        }
    }
}
