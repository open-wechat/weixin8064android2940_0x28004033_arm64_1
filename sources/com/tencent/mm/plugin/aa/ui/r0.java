package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class r0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ AARemittanceUI f68568a;

    public r0(AARemittanceUI aARemittanceUI) {
        this.f68568a = aARemittanceUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        wq4.v vVar = (wq4.v) obj;
        AARemittanceUI aARemittanceUI = this.f68568a;
        if (!((WalletBaseUI) aARemittanceUI).mKindaEnable) {
            aARemittanceUI.hideLoading();
        }
        if (vVar == null) {
            return null;
        }
        Object[] objArr = new Object[2];
        wq4.a aVar = vVar.f412129m;
        objArr[0] = aVar;
        objArr[1] = Integer.valueOf(aVar != null ? aVar.f394322d : 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "aapay return, alertItem: %s, alertItem.flag: %s", objArr);
        wq4.a aVar2 = vVar.f412129m;
        if (aVar2 == null || aVar2.f394322d != 1) {
            AARemittanceUI.Y6(aARemittanceUI, vVar);
            return null;
        }
        String str = aVar2.f394323e;
        String str2 = aVar2.f394324f;
        String str3 = aVar2.f394325g;
        com.tencent.mm.ui.widget.dialog.a aVar3 = new com.tencent.mm.ui.widget.dialog.a();
        aVar3.f198335s = str;
        aVar3.f198338v = str3;
        aVar3.E = new o0(this, vVar);
        aVar3.f198339w = str2;
        aVar3.F = new q0(this);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(aARemittanceUI, R.style.wd);
        g0Var.e(aVar3);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar3.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        aARemittanceUI.hideLoading();
        return null;
    }
}
