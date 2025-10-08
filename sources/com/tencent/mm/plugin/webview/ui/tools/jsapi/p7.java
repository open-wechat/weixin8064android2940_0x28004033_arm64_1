package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class p7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q7 f175215d;

    public p7(q7 q7Var) {
        this.f175215d = q7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q7 q7Var = this.f175215d;
        q7Var.f175233e.j5(q7Var.f175232d, "nfcCheckState:nfc_off", null);
    }
}
