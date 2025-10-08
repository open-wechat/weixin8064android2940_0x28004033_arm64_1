package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class s9 implements DialogInterface.OnClickListener {
    public s9(u9 u9Var) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(s9.class.getName());
        sb6.append(",R200_200,");
        rg0.j1.b();
        sb6.append(rg0.m.f("R200_200"));
        sb6.append(",2");
        l01.a.c(10645, true, sb6.toString());
    }
}
