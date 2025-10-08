package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f176939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f176940e;

    public b(PBool pBool, com.tencent.xweb.z zVar) {
        this.f176939d = pBool;
        this.f176940e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsAlert, onConfirm", null);
        this.f176939d.value = true;
        this.f176940e.b();
    }
}
