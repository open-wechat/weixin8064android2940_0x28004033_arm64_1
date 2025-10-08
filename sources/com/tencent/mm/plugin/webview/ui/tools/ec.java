package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public class ec implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f174062d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f174063e;

    /* renamed from: f */
    public final /* synthetic */ mc f174064f;

    public ec(mc mcVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f174064f = mcVar;
        this.f174062d = pBool;
        this.f174063e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f174062d.value = true;
        this.f174063e.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm confirm %d", Integer.valueOf(this.f174064f.f175645c.U1));
    }
}
