package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class n0 implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ AARemittanceUI f68534a;

    public n0(AARemittanceUI aARemittanceUI) {
        this.f68534a = aARemittanceUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "aapay failed: %s", obj);
        AARemittanceUI aARemittanceUI = this.f68534a;
        aARemittanceUI.hideLoading();
        if (obj == null) {
            AARemittanceUI.Z6(aARemittanceUI, aARemittanceUI.getString(R.string.ap));
            return;
        }
        if (!(obj instanceof wq4.a)) {
            if (!(obj instanceof String) || obj.toString().equalsIgnoreCase("ok")) {
                return;
            }
            AARemittanceUI.Z6(aARemittanceUI, obj.toString());
            return;
        }
        wq4.a aVar = (wq4.a) obj;
        String str = aVar.f394323e;
        String str2 = aVar.f394324f;
        String str3 = aVar.f394325g;
        com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
        aVar2.f198335s = str;
        aVar2.f198338v = str3;
        aVar2.E = new k0(this, aVar);
        aVar2.f198339w = str2;
        aVar2.F = new m0(this);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(aARemittanceUI, R.style.wd);
        g0Var.e(aVar2);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar2.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
