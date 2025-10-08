package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public class hc implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f174766d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f174767e;

    /* renamed from: f */
    public final /* synthetic */ mc f174768f;

    public hc(mc mcVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f174768f = mcVar;
        this.f174766d = pBool;
        this.f174767e = zVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        Integer numValueOf = Integer.valueOf(this.f174768f.f175645c.U1);
        PBool pBool = this.f174766d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm, onDismiss %d, %b", numValueOf, Boolean.valueOf(pBool.value));
        if (pBool.value) {
            return;
        }
        this.f174767e.a();
    }
}
