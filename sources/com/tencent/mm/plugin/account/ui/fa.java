package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class fa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v9 f69527d;

    public fa(v9 v9Var) {
        this.f69527d = v9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        v9 v9Var = this.f69527d;
        Intent intentB = p7Var.b(v9Var.f69890d);
        intentB.addFlags(67108864);
        MobileInputUI mobileInputUI = v9Var.f69890d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(mobileInputUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$18", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileInputUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mobileInputUI, "com/tencent/mm/plugin/account/ui/MobileInputSmsPwdLoginLogic$18", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        v9Var.f69890d.finish();
    }
}
