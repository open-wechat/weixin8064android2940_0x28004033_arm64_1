package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class c3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d3 f134297d;

    public c3(d3 d3Var) {
        this.f134297d = d3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        zy2.e eVar = this.f134297d.f134305d.f134351e.f134178o;
        eVar.f448209e++;
        eVar.b();
    }
}
