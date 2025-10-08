package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class xf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RegSetInfoUI f69958f;

    public xf(RegSetInfoUI regSetInfoUI, com.tencent.mm.modelbase.n1 n1Var, String str) {
        this.f69958f = regSetInfoUI;
        this.f69956d = n1Var;
        this.f69957e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strN = ((com.tencent.mm.modelsimple.z0) this.f69956d).N();
        RegSetInfoUI regSetInfoUI = this.f69958f;
        regSetInfoUI.f69329p = strN;
        nt0.l8.f314322c.d("login_user_name", this.f69957e);
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(regSetInfoUI);
        intentB.addFlags(67108864);
        RegSetInfoUI regSetInfoUI2 = this.f69958f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(regSetInfoUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegSetInfoUI$17", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        regSetInfoUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(regSetInfoUI2, "com/tencent/mm/plugin/account/ui/RegSetInfoUI$17", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(regSetInfoUI.getClass().getName());
        sb6.append(",R200_900_phone,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_900_phone"));
        sb6.append(",4");
        l01.a.b(10645, sb6.toString());
        regSetInfoUI.finish();
    }
}
