package com.tencent.mm.plugin.webview.stub;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f173487d;

    public l(m mVar) {
        this.f173487d = mVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f173487d.f173490b.finish();
    }
}
