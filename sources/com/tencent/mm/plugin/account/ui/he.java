package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class he implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileRegAIOUI f69586d;

    public he(RegByMobileRegAIOUI regByMobileRegAIOUI) {
        this.f69586d = regByMobileRegAIOUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.b();
        sb6.append(rg0.m.e());
        sb6.append(",");
        sb6.append(this.f69586d.getClass().getName());
        sb6.append(",RE200_200,");
        rg0.j1.b();
        sb6.append(rg0.m.f("RE200_200"));
        sb6.append(",2");
        l01.a.c(10645, false, sb6.toString());
        l01.a.e("RE200_100");
    }
}
