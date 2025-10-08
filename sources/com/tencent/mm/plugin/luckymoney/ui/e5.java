package com.tencent.mm.plugin.luckymoney.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.em3;

/* loaded from: classes10.dex */
public class e5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em3 f138205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138206e;

    public e5(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, em3 em3Var) {
        this.f138206e = luckyMoneyHistoryEnvelopeUI;
        this.f138205d = em3Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            String str = this.f138205d.f398298f;
            int i17 = LuckyMoneyHistoryEnvelopeUI.D;
            LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138206e;
            luckyMoneyHistoryEnvelopeUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "do delete show source: %s", str);
            new com.tencent.mm.plugin.luckymoney.model.c(str).j().s(new i4(luckyMoneyHistoryEnvelopeUI, tw4.e1.N(luckyMoneyHistoryEnvelopeUI.getContext(), null, 3, R.style.f49779i6, luckyMoneyHistoryEnvelopeUI.getString(R.string.ggc), true, false, new h4(luckyMoneyHistoryEnvelopeUI)), str)).m(luckyMoneyHistoryEnvelopeUI);
        }
    }
}
