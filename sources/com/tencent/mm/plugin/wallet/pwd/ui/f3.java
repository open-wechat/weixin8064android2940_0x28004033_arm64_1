package com.tencent.mm.plugin.wallet.pwd.ui;

import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public class f3 implements q55.o {

    /* renamed from: a */
    public final /* synthetic */ WalletUniversalPayOrderUI f168983a;

    public f3(WalletUniversalPayOrderUI walletUniversalPayOrderUI) {
        this.f168983a = walletUniversalPayOrderUI;
    }

    @Override // q55.o
    public void a(int i16, int i17) {
        if (i16 == i17) {
            return;
        }
        int i18 = WalletUniversalPayOrderUI.f168941t;
        WalletUniversalPayOrderUI walletUniversalPayOrderUI = this.f168983a;
        walletUniversalPayOrderUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "do update unipay order", null);
        walletUniversalPayOrderUI.f168952r = tw4.e1.P(walletUniversalPayOrderUI, walletUniversalPayOrderUI.getString(R.string.tj), walletUniversalPayOrderUI.getString(R.string.kvq), false, false, new n3(walletUniversalPayOrderUI));
        walletUniversalPayOrderUI.f168943f.a(i16, i17);
        walletUniversalPayOrderUI.f168943f.notifyDataSetChanged();
        LinkedList linkedList = new LinkedList();
        List list = walletUniversalPayOrderUI.f168943f.f169031e;
        if (list != null) {
            linkedList.addAll(list);
        }
        new xe4.d(linkedList).j().s(new y2(walletUniversalPayOrderUI, i17, i16));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 10);
    }
}
