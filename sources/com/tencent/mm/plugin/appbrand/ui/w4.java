package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class w4 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandGuideUI f85070d;

    public w4(AppBrandGuideUI appBrandGuideUI) {
        this.f85070d = appBrandGuideUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f85070d.finish();
    }
}
