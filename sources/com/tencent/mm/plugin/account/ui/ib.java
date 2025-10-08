package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class ib implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f69608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f69609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MobileLoginOrForceReg f69610f;

    public ib(MobileLoginOrForceReg mobileLoginOrForceReg, com.tencent.mm.modelbase.n1 n1Var, String str) {
        this.f69610f = mobileLoginOrForceReg;
        this.f69608d = n1Var;
        this.f69609e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strN = ((com.tencent.mm.modelsimple.z0) this.f69608d).N();
        MobileLoginOrForceReg mobileLoginOrForceReg = this.f69610f;
        mobileLoginOrForceReg.f69205m = strN;
        nt0.l8.f314322c.d("login_user_name", this.f69609e);
        com.tencent.mm.vfs.w6.h(vj0.b.j() + "temp.avatar");
        Intent intentB = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.b(mobileLoginOrForceReg);
        intentB.addFlags(67108864);
        MobileLoginOrForceReg mobileLoginOrForceReg2 = this.f69610f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(mobileLoginOrForceReg2, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg$10", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        mobileLoginOrForceReg2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(mobileLoginOrForceReg2, "com/tencent/mm/plugin/account/ui/MobileLoginOrForceReg$10", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(ib.class.getName());
        sb6.append(",R200_600,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_600"));
        sb6.append(",4");
        l01.a.b(10645, sb6.toString());
        mobileLoginOrForceReg.M6();
        mobileLoginOrForceReg.finish();
    }
}
