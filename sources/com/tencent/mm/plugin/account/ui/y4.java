package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class y4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginIndepPass f69968d;

    public y4(LoginIndepPass loginIndepPass) {
        this.f69968d = loginIndepPass;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        LoginIndepPass loginIndepPass = this.f69968d;
        Intent intentB = p7Var.b(loginIndepPass);
        intentB.addFlags(67108864);
        LoginIndepPass loginIndepPass2 = this.f69968d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(loginIndepPass2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/LoginIndepPass$14", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginIndepPass2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(loginIndepPass2, "com/tencent/mm/plugin/account/ui/LoginIndepPass$14", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        loginIndepPass.finish();
    }
}
