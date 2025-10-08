package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public class kc implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f175558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f175559e;

    public kc(mc mcVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f175558d = pBool;
        this.f175559e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsAlert, onConfirm", null);
        this.f175558d.value = true;
        this.f175559e.b();
    }
}
