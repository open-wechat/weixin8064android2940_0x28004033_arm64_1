package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class g6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i6 f175021d;

    public g6(i6 i6Var) {
        this.f175021d = i6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f175021d.f175073d.f175435g.cancel();
    }
}
