package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ j f177096d;

    /* renamed from: e */
    public final /* synthetic */ PBool f177097e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.xweb.z f177098f;

    public i(j jVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f177096d = jVar;
        this.f177097e = pBool;
        this.f177098f = zVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Integer numValueOf = Integer.valueOf(this.f177096d.f177177d);
        PBool pBool = this.f177097e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommWebChromeClient", "onJsConfirm, onDismiss %d, %b", numValueOf, Boolean.valueOf(pBool.value));
        if (pBool.value) {
            return;
        }
        this.f177098f.a();
    }
}
