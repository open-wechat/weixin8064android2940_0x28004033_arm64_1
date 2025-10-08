package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f177057d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f177058e;

    /* renamed from: f */
    public final /* synthetic */ j f177059f;

    public g(PBool pBool, com.tencent.xweb.z zVar, j jVar) {
        this.f177057d = pBool;
        this.f177058e = zVar;
        this.f177059f = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f177057d.value = true;
        this.f177058e.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm confirm %d", Integer.valueOf(this.f177059f.f177177d));
    }
}
