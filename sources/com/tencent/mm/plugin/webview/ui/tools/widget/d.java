package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public final class d implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f176983d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f176984e;

    public d(PBool pBool, com.tencent.xweb.z zVar) {
        this.f176983d = pBool;
        this.f176984e = zVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsAlert, onDismiss", null);
        if (this.f176983d.value) {
            return;
        }
        this.f176984e.a();
    }
}
