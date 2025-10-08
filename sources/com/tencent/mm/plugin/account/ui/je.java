package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class je implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69640d;

    public je(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69640d = regByMobileRegAIOUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69640d;
        Intent intentB = p7Var.b(regByMobileRegAIOUI);
        intentB.addFlags(67108864);
        RegByMobileRegAIOUI regByMobileRegAIOUI2 = this.f69640d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(regByMobileRegAIOUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$22", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        regByMobileRegAIOUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(regByMobileRegAIOUI2, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$22", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(regByMobileRegAIOUI.getClass().getName());
        sb6.append(",L14,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L14"));
        sb6.append(",4");
        l01.a.b(10645, sb6.toString());
        regByMobileRegAIOUI.finish();
    }
}
