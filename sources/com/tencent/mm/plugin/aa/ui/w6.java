package com.tencent.mm.plugin.aa.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class w6 implements e65.e {

    /* renamed from: a */
    public final /* synthetic */ PaylistAAUI f68652a;

    public w6(PaylistAAUI paylistAAUI) {
        this.f68652a = paylistAAUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "onInterrupt: %s", obj);
        PaylistAAUI paylistAAUI = this.f68652a;
        paylistAAUI.hideLoading();
        if (obj == null || !(obj instanceof wq4.a)) {
            PaylistAAUI.a7(paylistAAUI, obj == null ? "" : obj.toString());
            return;
        }
        wq4.a aVar = (wq4.a) obj;
        String str = aVar.f394323e;
        String str2 = aVar.f394324f;
        String str3 = aVar.f394325g;
        AppCompatActivity context = paylistAAUI.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
        aVar2.f198335s = str;
        aVar2.f198338v = str3;
        aVar2.E = new v6(this, aVar);
        aVar2.f198339w = str2;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar2);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar2.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }
}
