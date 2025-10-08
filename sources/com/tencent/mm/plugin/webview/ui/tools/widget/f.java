package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public final class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f177045d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f177046e;

    /* renamed from: f */
    public final /* synthetic */ j f177047f;

    public f(PBool pBool, com.tencent.xweb.z zVar, j jVar) {
        this.f177045d = pBool;
        this.f177046e = zVar;
        this.f177047f = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f177045d.value = true;
        this.f177046e.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm confirm %d", Integer.valueOf(this.f177047f.f177177d));
    }
}
