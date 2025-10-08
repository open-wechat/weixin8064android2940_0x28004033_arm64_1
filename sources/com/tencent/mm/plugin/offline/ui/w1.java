package com.tencent.mm.plugin.offline.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.t4;

/* loaded from: classes10.dex */
public class w1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletOfflineCoinPurseUI f143945d;

    public w1(WalletOfflineCoinPurseUI walletOfflineCoinPurseUI) {
        this.f143945d = walletOfflineCoinPurseUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        WalletOfflineCoinPurseUI walletOfflineCoinPurseUI = this.f143945d;
        if (itemId == 0) {
            pd3.l.n(walletOfflineCoinPurseUI);
            return;
        }
        if (menuItem.getItemId() == 1) {
            a1 a1Var = walletOfflineCoinPurseUI.J1;
            a1Var.getClass();
            if (((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().f()) {
                tw4.e1.z(a1Var.f143781a, a1Var.b(R.string.l1i), "", a1Var.b(R.string.l1h), a1Var.b(R.string.l1n), new q0(a1Var), new r0(a1Var));
                return;
            }
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(a1Var.f143781a);
            r1Var.g(a1Var.b(R.string.l1j));
            String strB = a1Var.b(R.string.f49366l22);
            String strB2 = a1Var.b(R.string.l1h);
            String strB3 = a1Var.b(R.string.l1n);
            com.tencent.mm.ui.widget.dialog.a aVar = r1Var.f198587a.f198396b;
            aVar.f198340x = strB;
            aVar.f198341y = strB2;
            aVar.f198342z = strB3;
            n0 n0Var = new n0(a1Var);
            o0 o0Var = new o0(a1Var);
            p0 p0Var = new p0(a1Var);
            aVar.I = n0Var;
            aVar.f198314J = o0Var;
            aVar.K = p0Var;
            r1Var.o();
        }
    }
}
