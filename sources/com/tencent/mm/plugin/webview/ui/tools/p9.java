package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class p9 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n7 f176589d;

    public p9(n7 n7Var) {
        this.f176589d = n7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((WebViewUI) this.f176589d.f175795e.get()).f173806x0.x0(1, dialogInterface == null ? "" : ((com.tencent.mm.ui.widget.dialog.g0) dialogInterface).h(), 0);
    }
}
