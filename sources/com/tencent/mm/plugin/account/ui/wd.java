package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class wd implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f69929d;

    public wd(xd xdVar) {
        this.f69929d = xdVar;
    }

    @Override // a45.e
    public void K5(String str) {
        tw4.e1.i(this.f69929d.f69954e, R.string.it9, R.string.itb);
    }

    @Override // a45.e
    public void f1(String str) {
        xd xdVar = this.f69929d;
        RegByMobileRegAIOUI regByMobileRegAIOUI = xdVar.f69954e;
        int i16 = RegByMobileRegAIOUI.X;
        regByMobileRegAIOUI.f69272w = com.tencent.mm.sdk.platformtools.g5.h(regByMobileRegAIOUI.O6());
        RegByMobileRegAIOUI regByMobileRegAIOUI2 = xdVar.f69954e;
        regByMobileRegAIOUI2.f69271v = com.tencent.mm.sdk.platformtools.g5.a(regByMobileRegAIOUI2.f69265p);
        String str2 = xdVar.f69954e.f69271v + xdVar.f69954e.f69272w;
        xdVar.f69954e.hideVKB();
        RegByMobileRegAIOUI regByMobileRegAIOUI3 = xdVar.f69954e;
        if (c01.b.a(regByMobileRegAIOUI3, regByMobileRegAIOUI3.f69275z.getText().toString())) {
            RegByMobileRegAIOUI regByMobileRegAIOUI4 = xdVar.f69954e;
            if (regByMobileRegAIOUI4.P) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(regByMobileRegAIOUI4.f69266q)) {
                    RegByMobileRegAIOUI regByMobileRegAIOUI5 = xdVar.f69954e;
                    regByMobileRegAIOUI5.f69266q = cv0.b.c(regByMobileRegAIOUI5.f69265p);
                }
                c01.b.c(xdVar.f69954e, xdVar.f69954e.getString(xdVar.f69954e.f69266q.equalsIgnoreCase("cn") ? R.string.gbd : R.string.gbe, com.tencent.mm.sdk.platformtools.k2.d(), xdVar.f69954e.f69266q, "reg", 1, 0), 30847, false);
                return;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(regByMobileRegAIOUI4.I)) {
                xdVar.f69954e.L6(str2);
            } else {
                xdVar.f69954e.S6();
            }
        }
    }

    @Override // a45.e
    public void z0(String str) {
        tw4.e1.i(this.f69929d.f69954e, R.string.it_, R.string.itb);
    }
}
