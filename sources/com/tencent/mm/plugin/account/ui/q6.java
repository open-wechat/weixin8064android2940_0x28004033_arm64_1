package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69776e;

    public q6(LoginUI loginUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f69776e = loginUI;
        this.f69775d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        LoginUI loginUI = this.f69776e;
        Intent intentB = p7Var.b(loginUI);
        intentB.addFlags(67108864);
        com.tencent.mm.modelbase.n1 n1Var = this.f69775d;
        intentB.putExtra("kstyle_show_bind_mobile_afterauth", ((com.tencent.mm.modelsimple.v0) n1Var).R());
        intentB.putExtra("kstyle_bind_wording", ((com.tencent.mm.modelsimple.v0) n1Var).T());
        intentB.putExtra("kstyle_bind_recommend_show", ((com.tencent.mm.modelsimple.v0) n1Var).S());
        LoginUI loginUI2 = this.f69776e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(loginUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginUI$20", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(loginUI2, "com/tencent/mm/plugin/account/ui/LoginUI$20", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginUI.finish();
    }
}
