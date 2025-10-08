package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class x4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandGuideUI f85102d;

    public x4(AppBrandGuideUI appBrandGuideUI) {
        this.f85102d = appBrandGuideUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ql3.f.INSTANCE.c(14750, 2, "");
        this.f85102d.finish();
    }
}
