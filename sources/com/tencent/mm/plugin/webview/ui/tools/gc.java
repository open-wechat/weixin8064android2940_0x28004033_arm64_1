package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class gc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.xweb.z f174744d;

    /* renamed from: e */
    public final /* synthetic */ mc f174745e;

    public gc(mc mcVar, com.tencent.xweb.z zVar) {
        this.f174745e = mcVar;
        this.f174744d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f174744d.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm cancel %d", Integer.valueOf(this.f174745e.f175645c.U1));
    }
}
