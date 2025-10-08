package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class o8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMFBLoginUI f69736d;

    public o8(MMFBLoginUI mMFBLoginUI) {
        this.f69736d = mMFBLoginUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        MMFBLoginUI mMFBLoginUI = this.f69736d;
        Intent intentB = p7Var.b(mMFBLoginUI);
        intentB.addFlags(67108864);
        MMFBLoginUI mMFBLoginUI2 = this.f69736d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(mMFBLoginUI2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MMFBLoginUI$6", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mMFBLoginUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mMFBLoginUI2, "com/tencent/mm/plugin/account/ui/MMFBLoginUI$6", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(mMFBLoginUI.getClass().getName());
        sb6.append(",L14,");
        rg0.j1.b();
        sb6.append(rg0.m.f("L14"));
        sb6.append(",4");
        l01.a.b(10645, sb6.toString());
        mMFBLoginUI.finish();
    }
}
