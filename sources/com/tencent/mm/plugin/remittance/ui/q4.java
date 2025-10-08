package com.tencent.mm.plugin.remittance.ui;

import android.app.Dialog;
import android.os.Looper;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import dl.k10;
import wq4.y45;

/* loaded from: classes10.dex */
public class q4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wallet.balance.model.lqt.z0 f148594a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Dialog f148595b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f148596c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148597d;

    public q4(RemittanceDetailUI remittanceDetailUI, com.tencent.mm.plugin.wallet.balance.model.lqt.z0 z0Var, Dialog dialog, String str) {
        this.f148597d = remittanceDetailUI;
        this.f148594a = z0Var;
        this.f148595b = dialog;
        this.f148596c = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws ClassNotFoundException {
        y45 y45Var = (y45) obj;
        if (y45Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "fetch detail success, account_type: %s, is_hide_close_account_btn: %s", Integer.valueOf(y45Var.C), Boolean.valueOf(y45Var.B));
            this.f148594a.f167732e.b(y45Var.C, 2);
            if (me4.f1.aa().da().f345170h == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "publish WalletGetUserInfoEvent", null);
                WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
                k10 k10Var = walletGetUserInfoEvent.f52299g;
                k10Var.f213374a = 1;
                k10Var.f213375b = true;
                k10Var.f213376c = true;
                walletGetUserInfoEvent.f52300h.f213458a = new p4(this, y45Var);
                walletGetUserInfoEvent.b(Looper.myLooper());
            } else {
                RemittanceDetailUI.O6(this.f148597d, y45Var, this.f148595b, this.f148596c);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "fetch detail failed", null);
        }
        return null;
    }
}
