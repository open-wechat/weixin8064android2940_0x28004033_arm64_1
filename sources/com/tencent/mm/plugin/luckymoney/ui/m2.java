package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.os.Looper;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import dl.k10;
import wq4.y45;

/* loaded from: classes10.dex */
public class m2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.z0 f138554a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dialog f138555b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f138556c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138557d;

    public m2(LuckyMoneyDetailUI luckyMoneyDetailUI, com.tencent.mm.plugin.wallet.balance.model.lqt.z0 z0Var, Dialog dialog, String str) {
        this.f138557d = luckyMoneyDetailUI;
        this.f138554a = z0Var;
        this.f138555b = dialog;
        this.f138556c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        y45 y45Var = (y45) obj;
        if (y45Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "fetch detail success, account_type: %s, is_hide_close_account_btn: %s", Integer.valueOf(y45Var.C), Boolean.valueOf(y45Var.B));
            this.f138554a.f167732e.b(y45Var.C, 6);
            if (me4.f1.aa().da().f345170h == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "publish WalletGetUserInfoEvent", null);
                WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
                k10 k10Var = walletGetUserInfoEvent.f52299g;
                k10Var.f213374a = 1;
                k10Var.f213375b = true;
                k10Var.f213376c = true;
                walletGetUserInfoEvent.f52300h.f213458a = new l2(this, y45Var);
                walletGetUserInfoEvent.b(Looper.myLooper());
            } else {
                LuckyMoneyDetailUI.P6(this.f138557d, y45Var, this.f138555b, this.f138556c);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "fetch detail failed", null);
        }
        return null;
    }
}
