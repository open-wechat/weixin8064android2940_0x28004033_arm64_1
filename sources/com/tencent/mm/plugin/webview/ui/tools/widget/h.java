package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.xweb.z f177074d;

    /* renamed from: e */
    public final /* synthetic */ j f177075e;

    public h(com.tencent.xweb.z zVar, j jVar) {
        this.f177074d = zVar;
        this.f177075e = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f177074d.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm cancel %d", Integer.valueOf(this.f177075e.f177177d));
    }
}
