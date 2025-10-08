package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class gf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelsimple.z0 f69563d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69564e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69565f;

    public gf(RegByMobileSendSmsUI regByMobileSendSmsUI, com.tencent.mm.modelsimple.z0 z0Var, String str) {
        this.f69565f = regByMobileSendSmsUI;
        this.f69563d = z0Var;
        this.f69564e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strN = this.f69563d.N();
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69565f;
        regByMobileSendSmsUI.f69290v = strN;
        nt0.l8.f314322c.d("login_user_name", this.f69564e);
        com.tencent.mm.vfs.w6.h(vj0.b.j() + "temp.avatar");
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(regByMobileSendSmsUI);
        intentB.addFlags(67108864);
        RegByMobileSendSmsUI regByMobileSendSmsUI2 = this.f69565f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(regByMobileSendSmsUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$9", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        regByMobileSendSmsUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(regByMobileSendSmsUI2, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$9", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(gf.class.getName());
        sb6.append(",R200_600,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_600"));
        sb6.append(",4");
        l01.a.b(10645, sb6.toString());
        regByMobileSendSmsUI.finish();
        regByMobileSendSmsUI.L6();
    }
}
