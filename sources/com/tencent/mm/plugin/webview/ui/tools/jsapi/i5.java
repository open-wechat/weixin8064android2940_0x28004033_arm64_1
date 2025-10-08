package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class i5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f175072d;

    public i5(j5 j5Var) {
        this.f175072d = j5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        j5 j5Var = this.f175072d;
        j5Var.f175091e.Q.removeCallbacksAndMessages(null);
        y0 y0Var = j5Var.f175091e;
        y0Var.P = null;
        y0Var.S = true;
        y0Var.j5(y0Var.f175433e, "geo_location:fail_gps_closed", null);
    }
}
