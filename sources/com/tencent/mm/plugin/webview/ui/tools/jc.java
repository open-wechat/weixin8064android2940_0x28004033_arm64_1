package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public class jc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f174823d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f174824e;

    public jc(mc mcVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f174823d = pBool;
        this.f174824e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsAlert, onConfirm", null);
        this.f174823d.value = true;
        this.f174824e.b();
    }
}
