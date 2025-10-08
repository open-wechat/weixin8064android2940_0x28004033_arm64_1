package com.tencent.mm.plugin.finder.profile.widget;

import java.util.ArrayList;
import java.util.Iterator;
import pp2.ya;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class x3 implements com.tencent.mm.ui.widget.dialog.m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b4 f117943a;

    public x3(b4 b4Var) {
        this.f117943a = b4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public final void dismiss() {
        ArrayList arrayList = new ArrayList();
        b4 b4Var = this.f117943a;
        Iterator it = ((ArrayList) b4Var.f117641n).iterator();
        while (it.hasNext()) {
            arrayList.add(((v2) it.next()).f117910a);
        }
        ya yaVar = b4Var.f117651x;
        if (yaVar != null) {
            sv1 sv1Var = b4Var.f117645r;
            yaVar.a(arrayList, sv1Var != null ? sv1Var.getInteger(3) : 0, b4Var.f117646s, b4Var.f117648u);
        }
    }
}
