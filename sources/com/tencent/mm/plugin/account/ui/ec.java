package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ec implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69503d;

    /* renamed from: e */
    public final /* synthetic */ String f69504e;

    /* renamed from: f */
    public final /* synthetic */ tc f69505f;

    public ec(tc tcVar, com.tencent.mm.modelbase.n1 n1Var, String str) {
        this.f69505f = tcVar;
        this.f69503d = n1Var;
        this.f69504e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((com.tencent.mm.modelsimple.z0) this.f69503d).N();
        tc tcVar = this.f69505f;
        tcVar.getClass();
        nt0.l8.f314322c.d("login_user_name", this.f69504e);
        com.tencent.mm.vfs.w6.h(vj0.b.j() + "temp.avatar");
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(tcVar.f69839d);
        intentB.addFlags(67108864);
        MobileVerifyUI mobileVerifyUI = tcVar.f69839d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(mobileVerifyUI, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileVerifyRegLogic$10", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileVerifyUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mobileVerifyUI, "com/tencent/mm/plugin/account/ui/MobileVerifyRegLogic$10", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(tcVar.f69839d.getClass().getName());
        sb6.append(",R200_900_phone,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_900_phone"));
        sb6.append(",4");
        l01.a.b(10645, sb6.toString());
        tcVar.c();
        tcVar.f69839d.finish();
    }
}
