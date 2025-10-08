package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LuckyMoneyBusiReceiveUIV2 f139077d;

    public z0(LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2) {
        this.f139077d = luckyMoneyBusiReceiveUIV2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyBusiReceiveUIV2 luckyMoneyBusiReceiveUIV2 = this.f139077d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) luckyMoneyBusiReceiveUIV2.H.getLayoutParams();
        int width = (int) (luckyMoneyBusiReceiveUIV2.f137333h.getWidth() * 1.1f);
        layoutParams.width = width;
        layoutParams.height = (int) (width * 1.72f);
        luckyMoneyBusiReceiveUIV2.H.setLayoutParams(layoutParams);
    }
}
