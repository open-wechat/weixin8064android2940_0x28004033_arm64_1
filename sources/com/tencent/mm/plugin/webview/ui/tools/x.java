package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f177465d;

    public x(y yVar) {
        this.f177465d = yVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        y yVar = this.f177465d;
        yVar.f177476d.f174049f.setResult(1);
        yVar.f177476d.f174049f.finish();
    }
}
