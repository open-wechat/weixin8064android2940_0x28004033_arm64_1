package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* loaded from: classes10.dex */
public class t extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.luckymoney.model.z0 f138814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f138815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyBusiDetailUI f138816f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI, com.tencent.mm.plugin.luckymoney.model.z0 z0Var, Context context) {
        super(false);
        this.f138816f = luckyMoneyBusiDetailUI;
        this.f138814d = z0Var;
        this.f138815e = context;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = this.f138814d;
        boolean zIsEmpty = TextUtils.isEmpty(z0Var.N);
        LuckyMoneyBusiDetailUI luckyMoneyBusiDetailUI = this.f138816f;
        if (zIsEmpty) {
            com.tencent.mm.wallet_core.ui.r1.s0(12, 1);
            mq4.z.a(luckyMoneyBusiDetailUI.getContext(), 1);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiDetailUI", "detail.changeUrl is empty", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "detail.changeUrl:" + z0Var.N, null);
        if (z0Var.N.startsWith("weixin://wxpay")) {
            com.tencent.mm.wallet_core.ui.r1.s0(12, 1);
            mq4.z.a(luckyMoneyBusiDetailUI.getContext(), 1);
        } else {
            com.tencent.mm.wallet_core.ui.r1.s0(7, 1);
            com.tencent.mm.wallet_core.ui.r1.Y(this.f138815e, z0Var.N, true);
        }
    }
}
