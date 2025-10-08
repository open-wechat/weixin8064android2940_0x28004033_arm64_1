package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class i2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f177102d;

    public i2(o2 o2Var, com.tencent.xweb.z zVar) {
        this.f177102d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f177102d.b();
    }
}
