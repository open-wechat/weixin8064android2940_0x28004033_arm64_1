package com.tencent.mm.plugin.luckymoney.ui;

import androidx.transition.Transition;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class wk implements n5.b1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ am f138995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138996e;

    public wk(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, am amVar) {
        this.f138996e = luckyMoneyPickEnvelopeUI;
        this.f138995d = amVar;
    }

    @Override // n5.b1
    public void a(Transition transition) {
    }

    @Override // n5.b1
    public void b(Transition transition) {
        this.f138995d.itemView.postDelayed(new uk(this), 300L);
    }

    @Override // n5.b1
    public void c(Transition transition) {
    }

    @Override // n5.b1
    public void d(Transition transition) {
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138996e;
        tw4.h7.d(null, luckyMoneyPickEnvelopeUI.getContext().getResources().getString(R.string.gk_), luckyMoneyPickEnvelopeUI.getContext(), 2, new vk(this));
    }
}
