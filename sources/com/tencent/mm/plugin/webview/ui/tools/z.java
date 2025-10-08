package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f177499d;

    public z(a0 a0Var) {
        this.f177499d = a0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a0 a0Var = this.f177499d;
        a0Var.f173825d.f174049f.setResult(1);
        a0Var.f173825d.f174049f.finish();
    }
}
