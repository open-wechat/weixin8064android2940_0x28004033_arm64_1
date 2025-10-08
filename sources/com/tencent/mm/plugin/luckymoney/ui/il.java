package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.net.Uri;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class il implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138414e;

    public il(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI, String str) {
        this.f138414e = luckyMoneyPickEnvelopeUI;
        this.f138413d = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "[dealOpenExchangeUrl] click exchange tv", null);
        Uri.Builder builderBuildUpon = Uri.parse(this.f138413d).buildUpon();
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138414e;
        builderBuildUpon.appendQueryParameter("sessionId", luckyMoneyPickEnvelopeUI.K);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", builderBuildUpon.build().toString());
        intent.putExtra("showShare", false);
        intent.putExtra("KRightBtn", true);
        com.tencent.mm.wallet_core.ui.r1.X(luckyMoneyPickEnvelopeUI.getContext(), intent, 1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, 22, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137877x + 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w + 1), luckyMoneyPickEnvelopeUI.L, luckyMoneyPickEnvelopeUI.S6(), luckyMoneyPickEnvelopeUI.K, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137865o.getItemCount() - 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.R6()), Integer.valueOf(luckyMoneyPickEnvelopeUI.b7()), luckyMoneyPickEnvelopeUI.a7());
        return false;
    }
}
