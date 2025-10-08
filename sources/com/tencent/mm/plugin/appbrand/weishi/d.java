package com.tencent.mm.plugin.appbrand.weishi;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h7 f85707d;

    /* renamed from: e */
    public final /* synthetic */ i f85708e;

    public d(i iVar, h7 h7Var) {
        this.f85708e = iVar;
        this.f85707d = h7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f85708e;
        iVar.getClass();
        h7 h7Var = this.f85707d;
        i1 i1Var = new i1(h7Var.getF139119d(), false, 1);
        iVar.f85715g = i1Var;
        i1Var.f198461i = new e(iVar);
        i1Var.f198469q = new f(iVar, h7Var);
        i1Var.K1 = true;
        i1Var.O1 = true;
        i1Var.u();
        h7Var.x(new g(iVar, h7Var));
        h7Var.f(new h(iVar, h7Var));
    }
}
