package com.tencent.mm.plugin.luckymoney.ui;

import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: classes7.dex */
public final class w8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138981d;

    public w8(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138981d = luckyMoneyNewDetailUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        int i16 = LuckyMoneyNewDetailUI.f137478l3;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138981d;
        luckyMoneyNewDetailUI.getClass();
        new DisplayMetrics();
        DisplayMetrics displayMetrics = luckyMoneyNewDetailUI.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            int i17 = displayMetrics.widthPixels;
            double d16 = i17 / luckyMoneyNewDetailUI.f137501j3;
            int i18 = (int) (luckyMoneyNewDetailUI.f137503k3 * d16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fixBgAreaHeight] screen  width: %d, scale : %f, fixedHeight: %d", Integer.valueOf(i17), Double.valueOf(d16), Integer.valueOf(i18));
            RelativeLayout relativeLayout = luckyMoneyNewDetailUI.I;
            if (relativeLayout != null) {
                RelativeLayout relativeLayout2 = luckyMoneyNewDetailUI.I;
                relativeLayout.setLayoutParams(new LinearLayout.LayoutParams((relativeLayout2 == null || (layoutParams = relativeLayout2.getLayoutParams()) == null) ? 0 : layoutParams.width, i18));
            }
        }
        RelativeLayout relativeLayout3 = luckyMoneyNewDetailUI.I;
        if (relativeLayout3 == null) {
            return;
        }
        relativeLayout3.setVisibility(0);
    }
}
