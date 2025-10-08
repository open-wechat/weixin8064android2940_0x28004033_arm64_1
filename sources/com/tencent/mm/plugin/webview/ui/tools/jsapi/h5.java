package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public class h5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f175050d;

    public h5(j5 j5Var) {
        this.f175050d = j5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        y0 y0Var = this.f175050d.f175091e;
        y0Var.S = false;
        Context context = y0Var.f175432d;
        if (context != null) {
            com.tencent.mm.sdk.platformtools.l2.c(context);
        }
    }
}
