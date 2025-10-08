package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Activity;
import android.app.Dialog;
import android.os.Looper;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import dl.k10;
import dl.l10;
import wq4.y45;

/* loaded from: classes10.dex */
public final class q7 implements com.tencent.mm.plugin.wallet.balance.model.lqt.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f138706a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.e1 f138707b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138708c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f138709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f138710e;

    public q7(Activity activity, com.tencent.mm.plugin.wallet.balance.model.lqt.e1 e1Var, LuckyMoneyNewDetailUI luckyMoneyNewDetailUI, Dialog dialog, String str) {
        this.f138706a = activity;
        this.f138707b = e1Var;
        this.f138708c = luckyMoneyNewDetailUI;
        this.f138709d = dialog;
        this.f138710e = str;
    }

    @Override // com.tencent.mm.plugin.wallet.balance.model.lqt.d1
    public void call(Object obj) {
        y45 y45Var = (y45) obj;
        if (y45Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fetchLqtDetail] failed", null);
            return;
        }
        Activity activity = this.f138706a;
        if (activity.isFinishing() || activity.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fetchLqtDetail] this activity has finished", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fetchLqtDetail] success, account_type: %s, is_hide_close_account_btn: %s", Integer.valueOf(y45Var.C), Boolean.valueOf(y45Var.B));
        this.f138707b.f167601a.f167732e.b(y45Var.C, 6);
        Bankcard bankcard = me4.f1.aa().da().f345170h;
        String str = this.f138710e;
        Dialog dialog = this.f138709d;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138708c;
        if (bankcard != null) {
            LuckyMoneyNewDetailUI.P6(luckyMoneyNewDetailUI, y45Var, dialog, str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[fetchLqtDetail] publish WalletGetUserInfoEvent", null);
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        if (k10Var != null) {
            k10Var.f213374a = 1;
        }
        if (k10Var != null) {
            k10Var.f213375b = true;
        }
        if (k10Var != null) {
            k10Var.f213376c = true;
        }
        l10 l10Var = walletGetUserInfoEvent.f52300h;
        if (l10Var != null) {
            l10Var.f213458a = new p7(luckyMoneyNewDetailUI, y45Var, dialog, str);
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            walletGetUserInfoEvent.b(looperMyLooper);
        }
    }
}
