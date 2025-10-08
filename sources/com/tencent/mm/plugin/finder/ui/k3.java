package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import android.widget.EditText;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes9.dex */
public final class k3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCreateContactUI f121740d;

    public k3(FinderCreateContactUI finderCreateContactUI) {
        this.f121740d = finderCreateContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        fk2.k2.f230402a.B(5, null);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        a3 a3Var = FinderCreateContactUI.f120842x1;
        FinderCreateContactUI context = this.f121740d;
        context.getClass();
        int i16 = FinderCreateContactUI.E1;
        int i17 = FinderCreateContactUI.D1;
        int i18 = FinderCreateContactUI.C1;
        int i19 = context.S;
        a3 a3Var2 = FinderCreateContactUI.f120842x1;
        boolean z16 = FinderCreateContactUI.I1;
        String str = FinderCreateContactUI.J1;
        EditText editText = context.f120855t;
        if (editText == null) {
            kotlin.jvm.internal.o.o("nickEdt");
            throw null;
        }
        boolean z17 = !kotlin.jvm.internal.o.b(str, editText.getText().toString());
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
        f3Var.Na(0, 0, i16, false, i17, i18, i19, z16, z17, jzVar != null ? jzVar.J3() : null);
        context.setResult(2);
        context.Z6(2);
        context.finish();
        return true;
    }
}
