package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public class lc implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f175607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f175608e;

    public lc(mc mcVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f175607d = pBool;
        this.f175608e = zVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsAlert, onDismiss", null);
        if (this.f175607d.value) {
            return;
        }
        this.f175608e.a();
    }
}
