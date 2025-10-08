package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes10.dex */
public class ri implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNotHookReceiveUI f138762d;

    public ri(LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI) {
        this.f138762d = luckyMoneyNotHookReceiveUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNotHookReceiveUI luckyMoneyNotHookReceiveUI = this.f138762d;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) luckyMoneyNotHookReceiveUI.A.getLayoutParams();
        float width = luckyMoneyNotHookReceiveUI.f137824w.getWidth() * 1.0993f;
        layoutParams.width = Math.round(width);
        layoutParams.height = Math.round(width * 1.72f);
        luckyMoneyNotHookReceiveUI.A.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = luckyMoneyNotHookReceiveUI.f137824w.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width += (int) (is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a) * 1.0f);
            layoutParams2.height -= (int) (is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a) * 1.0f);
            luckyMoneyNotHookReceiveUI.f137824w.setLayoutParams(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = luckyMoneyNotHookReceiveUI.E.getLayoutParams();
        float fRound = Math.round(width * 0.98d);
        layoutParams3.width = Math.round(fRound);
        layoutParams3.height = Math.round(fRound * 1.72f);
        luckyMoneyNotHookReceiveUI.E.setLayoutParams(layoutParams3);
    }
}
