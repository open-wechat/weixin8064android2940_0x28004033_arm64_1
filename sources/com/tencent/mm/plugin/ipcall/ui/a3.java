package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class a3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallPackageUI f134276d;

    public a3(IPCallPackageUI iPCallPackageUI) {
        this.f134276d = iPCallPackageUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        zy2.e eVar = this.f134276d.f134178o;
        eVar.f448213i++;
        eVar.b();
    }
}
