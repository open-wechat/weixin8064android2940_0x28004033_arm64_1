package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.ArrayList;
import java.util.List;
import wq4.kw4;

/* loaded from: classes10.dex */
public class e3 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f168137a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletLqtPlanAddUI f168138b;

    public e3(WalletLqtPlanAddUI walletLqtPlanAddUI, List list) {
        this.f168138b = walletLqtPlanAddUI;
        this.f168137a = list;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() throws Throwable {
        WalletLqtPlanAddUI walletLqtPlanAddUI = this.f168138b;
        ye4.d dVar = walletLqtPlanAddUI.f167967p0;
        if (dVar != null) {
            dVar.c();
            int i16 = walletLqtPlanAddUI.f167967p0.f435252m;
            if (i16 < 0 || i16 >= this.f168137a.size()) {
                WalletLqtPlanAddUI.P6(walletLqtPlanAddUI);
                return;
            }
            Bankcard bankcard = (Bankcard) ((ArrayList) walletLqtPlanAddUI.H).get(walletLqtPlanAddUI.f167967p0.f435252m);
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
