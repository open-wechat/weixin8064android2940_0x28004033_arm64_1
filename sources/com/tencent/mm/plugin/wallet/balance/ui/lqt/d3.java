package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.view.MenuItem;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;
import java.util.List;
import wq4.kw4;

/* loaded from: classes10.dex */
public class d3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f168116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168117e;

    public d3(WalletLqtPlanAddUI walletLqtPlanAddUI, List list) {
        this.f168117e = walletLqtPlanAddUI;
        this.f168116d = list;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168117e;
        ye4.d dVar = walletLqtPlanAddUI.f167967p0;
        if (dVar != null) {
            dVar.c();
            if (i16 < 0 || i16 >= this.f168116d.size()) {
                WalletLqtPlanAddUI.P6(walletLqtPlanAddUI);
                return;
            }
            Bankcard bankcard = (Bankcard) ((ArrayList) walletLqtPlanAddUI.H).get(i16);
            kw4 kw4Var = walletLqtPlanAddUI.f167958J;
            kw4Var.f403514h = bankcard.field_bindSerial;
            kw4Var.f403512f = bankcard.field_bankcardType;
            kw4Var.f403521r = bankcard.field_bankName;
            kw4Var.f403513g = bankcard.field_bankcardTail;
            walletLqtPlanAddUI.W6();
            walletLqtPlanAddUI.Y6();
            WalletLqtPlanAddUI.Q6(walletLqtPlanAddUI);
        }
    }
}
