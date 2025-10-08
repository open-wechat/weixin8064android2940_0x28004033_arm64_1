package com.tencent.mm.plugin.webview.luggage;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class e2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f172172d;

    public e2(y1 y1Var) {
        this.f172172d = y1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        y1 y1Var = this.f172172d;
        y1Var.f172673t = null;
        y1Var.c();
    }
}
