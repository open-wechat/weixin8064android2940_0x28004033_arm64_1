package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes.dex */
public class z4 implements DialogInterface.OnKeyListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandGuideUI f85135d;

    public z4(AppBrandGuideUI appBrandGuideUI) {
        this.f85135d = appBrandGuideUI;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (4 != i16) {
            return false;
        }
        if (1 == keyEvent.getAction()) {
            ql3.f.INSTANCE.c(14750, 4, "");
            this.f85135d.finish();
        }
        return true;
    }
}
