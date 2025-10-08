package com.tencent.mm.plugin.luckymoney.model;

import android.content.DialogInterface;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class d4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e4 f136571d;

    public d4(e4 e4Var) {
        this.f136571d = e4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        e4 e4Var = this.f136571d;
        if (e4Var.f136586h == null || !e4Var.f136584f.isEmpty()) {
            return;
        }
        e4Var.f136586h.dismiss();
        Iterator it = e4Var.f136585g.iterator();
        while (it.hasNext()) {
            com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) it.next();
            rg0.j1.i();
            rg0.j1.n().f345592b.d(n1Var);
        }
        e4Var.f136585g.clear();
    }
}
