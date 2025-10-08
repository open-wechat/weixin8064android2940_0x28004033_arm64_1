package com.tencent.mm.plugin.wallet.pwd.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.oe6;
import wq4.pe6;
import wq4.pw3;

/* loaded from: classes8.dex */
public class d3 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pe6 f168972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WalletUniversalPayOrderUI f168973b;

    public d3(WalletUniversalPayOrderUI walletUniversalPayOrderUI, pe6 pe6Var) {
        this.f168973b = walletUniversalPayOrderUI;
        this.f168972a = pe6Var;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        oe6 oe6Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "click switch: %s", Boolean.valueOf(z16));
        WalletUniversalPayOrderUI walletUniversalPayOrderUI = this.f168973b;
        walletUniversalPayOrderUI.f168942e.setDragEnabled(z16);
        pe6 pe6Var = this.f168972a;
        if (z16) {
            if (pe6Var.f407323n != 1 || (oe6Var = pe6Var.f407324o) == null || x8.K0(oe6Var.f406522d)) {
                WalletUniversalPayOrderUI.L6(walletUniversalPayOrderUI);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "show open dialog", null);
                oe6 oe6Var2 = pe6Var.f407324o;
                AppCompatActivity context = walletUniversalPayOrderUI.getContext();
                com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
                aVar.f198315a = oe6Var2.f406522d;
                aVar.f198335s = oe6Var2.f406523e;
                aVar.A = false;
                pw3 pw3Var = oe6Var2.f406524f;
                if (pw3Var != null) {
                    aVar.f198339w = pw3Var.f407718d;
                    aVar.F = new z2(this);
                }
                pw3 pw3Var2 = oe6Var2.f406525g;
                if (pw3Var2 != null) {
                    aVar.f198338v = pw3Var2.f407718d;
                    aVar.E = new a3(this);
                }
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
                g0Var.e(aVar);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                walletUniversalPayOrderUI.addDialog(g0Var);
                g0Var.show();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 3);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 2);
            return;
        }
        if (walletUniversalPayOrderUI.f168953s) {
            walletUniversalPayOrderUI.f168953s = false;
            oe6 oe6Var3 = pe6Var.f407325p;
            if (oe6Var3 == null || x8.K0(oe6Var3.f406522d)) {
                WalletUniversalPayOrderUI.M6(walletUniversalPayOrderUI);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletUniversalPayOrderUI", "show close dialog", null);
                oe6 oe6Var4 = pe6Var.f407325p;
                AppCompatActivity context2 = walletUniversalPayOrderUI.getContext();
                com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
                aVar2.f198315a = oe6Var4.f406522d;
                aVar2.f198335s = oe6Var4.f406523e;
                aVar2.A = false;
                pw3 pw3Var3 = oe6Var4.f406524f;
                if (pw3Var3 != null) {
                    aVar2.f198339w = pw3Var3.f407718d;
                    aVar2.F = new b3(this);
                }
                pw3 pw3Var4 = oe6Var4.f406525g;
                if (pw3Var4 != null) {
                    aVar2.f198338v = pw3Var4.f407718d;
                    aVar2.E = new c3(this);
                }
                com.tencent.mm.ui.widget.dialog.g0 g0Var2 = new com.tencent.mm.ui.widget.dialog.g0(context2, R.style.f50314wd);
                g0Var2.e(aVar2);
                com.tencent.mm.ui.widget.dialog.a0 a0Var2 = aVar2.f198329m;
                if (a0Var2 != null) {
                    a0Var2.a(g0Var2.f198412r);
                }
                walletUniversalPayOrderUI.addDialog(g0Var2);
                g0Var2.show();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 7);
            }
        } else {
            WalletUniversalPayOrderUI.M6(walletUniversalPayOrderUI);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16343, 6);
    }
}
