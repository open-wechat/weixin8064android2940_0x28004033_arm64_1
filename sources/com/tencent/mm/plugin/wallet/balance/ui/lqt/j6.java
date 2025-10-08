package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.LinkedList;
import wq4.gy4;
import wq4.h35;
import wq4.x30;
import wq4.zm4;

/* loaded from: classes10.dex */
public class j6 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLqtSaveFetchUI f168210d;

    public j6(WalletLqtSaveFetchUI walletLqtSaveFetchUI) {
        this.f168210d = walletLqtSaveFetchUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        h35 h35Var;
        h35 h35Var2;
        View view;
        if (keyEvent == null || keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 66) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "click enter", null);
        WalletLqtSaveFetchUI walletLqtSaveFetchUI = this.f168210d;
        int i17 = walletLqtSaveFetchUI.T;
        View.OnClickListener onClickListener = walletLqtSaveFetchUI.F1;
        int i18 = 0;
        if (i17 == 2) {
            long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(walletLqtSaveFetchUI.f168032i.getText() + "", "100");
            Bankcard bankcard = walletLqtSaveFetchUI.V;
            boolean z16 = bankcard != null && bankcard.E0();
            zm4 zm4VarA = com.tencent.mm.plugin.wallet.balance.model.lqt.l1.b().a();
            if (jL0 <= 0 || !z16 || walletLqtSaveFetchUI.T != 2 || zm4VarA == null || zm4VarA.f416218v == null) {
                view = null;
            } else {
                int iW6 = walletLqtSaveFetchUI.W6();
                int i19 = zm4VarA.f416207h;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "showFetchToBalanceTips, lqtBalance: %s, bankBalance: %s", Integer.valueOf(iW6), Integer.valueOf(i19));
                long j16 = iW6 - i19;
                if (jL0 > j16) {
                    gy4 gy4Var = zm4VarA.f416218v;
                    x30 x30Var = gy4Var.f400379g;
                    if (x30Var != null && !TextUtils.isEmpty(x30Var.f413967d)) {
                        String str = x30Var.f413967d;
                        long j17 = jL0 - j16;
                        double dMax = Math.max(j17 / 1000.0d, 10.0d);
                        String strO = com.tencent.mm.wallet_core.ui.r1.o(walletLqtSaveFetchUI.T6(j17 + "", "100", 2));
                        walletLqtSaveFetchUI.f168051v1 = strO;
                        try {
                            str = String.format(str, strO, com.tencent.mm.wallet_core.ui.r1.o(walletLqtSaveFetchUI.T6(dMax + "", "100", 2)));
                        } catch (Exception unused) {
                        }
                        x30 x30Var2 = new x30();
                        x30Var2.f413971h = x30Var.f413971h;
                        x30Var2.f413970g = x30Var.f413970g;
                        x30Var2.f413968e = x30Var.f413968e;
                        x30Var2.f413969f = x30Var.f413969f;
                        x30Var2.f413967d = str;
                        gy4 gy4Var2 = new gy4();
                        gy4Var2.f400380h = gy4Var.f400380h;
                        gy4Var2.f400381i = gy4Var.f400381i;
                        gy4Var2.f400376d = gy4Var.f400376d;
                        gy4Var2.f400377e = gy4Var.f400377e;
                        gy4Var2.f400378f = gy4Var.f400378f;
                        gy4Var2.f400379g = x30Var2;
                        gy4Var = gy4Var2;
                    }
                    walletLqtSaveFetchUI.hideWcKb();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 11);
                    com.tencent.mm.plugin.wallet.balance.model.lqt.f0 f0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.f0();
                    f0Var.f167606a = gy4Var;
                    f0Var.f167607b = 12;
                    com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.g0(f0Var);
                    com.tencent.mm.plugin.wallet.balance.model.lqt.f0 f0Var2 = new com.tencent.mm.plugin.wallet.balance.model.lqt.f0();
                    f0Var2.f167606a = zm4VarA.f416219w;
                    com.tencent.mm.ui.widget.dialog.o3 o3VarF7 = walletLqtSaveFetchUI.f7(null, g0Var, new com.tencent.mm.plugin.wallet.balance.model.lqt.g0(f0Var2));
                    walletLqtSaveFetchUI.S6(o3VarF7, g0Var);
                    o3VarF7.A();
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 2);
                } else {
                    view = null;
                }
            }
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 2);
        } else {
            long jL02 = com.tencent.mm.wallet_core.ui.r1.l0(walletLqtSaveFetchUI.f168032i.getText() + "", "100");
            if (jL02 == 0) {
                if (onClickListener != null) {
                    onClickListener.onClick(null);
                }
            } else if (walletLqtSaveFetchUI.T != 1) {
                if (onClickListener != null) {
                    onClickListener.onClick(null);
                }
            } else if (com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q.f167660o != null) {
                int i26 = 0;
                while (true) {
                    com.tencent.mm.plugin.wallet.balance.model.lqt.l0 l0Var = com.tencent.mm.plugin.wallet.balance.model.lqt.l0.f167643q;
                    if (i26 >= l0Var.f167660o.size()) {
                        h35Var = null;
                        break;
                    }
                    h35Var2 = (h35) l0Var.f167660o.get(i26);
                    if (jL02 >= h35Var2.f400498d && jL02 < h35Var2.f400499e) {
                        LinkedList linkedList = h35Var2.f400501g;
                        if (linkedList == null || linkedList.size() <= 0) {
                            break;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "has tmpDialog.bind_serial_list", null);
                        if (linkedList.contains(walletLqtSaveFetchUI.V.field_bindSerial)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "contain tmpDialog.bind_serial_list", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17084, 30, Long.valueOf(jL02));
                            walletLqtSaveFetchUI.f168043r1 = true;
                            i18 = 100;
                            break;
                        }
                    }
                    i26++;
                }
                h35Var = h35Var2;
                if (h35Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "should show dialog with amount from %d to %d, with wording : %s", Long.valueOf(h35Var.f400498d), Long.valueOf(h35Var.f400499e), h35Var.f400500f.f400379g.f413967d);
                    walletLqtSaveFetchUI.hideWcKb();
                    com.tencent.mm.plugin.wallet.balance.model.lqt.f0 f0Var3 = new com.tencent.mm.plugin.wallet.balance.model.lqt.f0();
                    f0Var3.f167606a = h35Var.f400500f;
                    f0Var3.f167607b = i18;
                    com.tencent.mm.plugin.wallet.balance.model.lqt.g0 g0Var2 = new com.tencent.mm.plugin.wallet.balance.model.lqt.g0(f0Var3);
                    com.tencent.mm.ui.widget.dialog.o3 o3VarF72 = walletLqtSaveFetchUI.f7(null, g0Var2, null);
                    walletLqtSaveFetchUI.S6(o3VarF72, g0Var2);
                    o3VarF72.A();
                } else if (onClickListener != null) {
                    onClickListener.onClick(null);
                }
            } else if (onClickListener != null) {
                onClickListener.onClick(null);
            }
        }
        return true;
    }
}
