package com.tencent.mm.plugin.wallet.pay.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletPayUI f168744d;

    public e0(WalletPayUI walletPayUI) {
        this.f168744d = walletPayUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Orders orders;
        List list;
        WalletPayUI walletPayUI = this.f168744d;
        m2.j(walletPayUI.f168695e, "click continue pay", null);
        if (walletPayUI.f168717v != null && (orders = walletPayUI.f168696f) != null && (list = orders.M) != null && ((ArrayList) list).size() > 0) {
            if (walletPayUI.f168717v.f181649e == 8) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15368, 2, 2, 3, ((Orders.Commodity) ((ArrayList) walletPayUI.f168696f.M).get(0)).f169684r);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15368, 1, 2, 3, ((Orders.Commodity) ((ArrayList) walletPayUI.f168696f.M).get(0)).f169684r);
            }
        }
        walletPayUI.S6();
    }
}
