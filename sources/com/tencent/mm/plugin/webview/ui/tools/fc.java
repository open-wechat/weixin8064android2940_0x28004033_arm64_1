package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes6.dex */
public class fc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PBool f174128d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.xweb.z f174129e;

    /* renamed from: f */
    public final /* synthetic */ mc f174130f;

    public fc(mc mcVar, PBool pBool, com.tencent.xweb.z zVar) {
        this.f174130f = mcVar;
        this.f174128d = pBool;
        this.f174129e = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f174128d.value = true;
        this.f174129e.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUI", "onJsConfirm confirm %d", Integer.valueOf(this.f174130f.f175645c.U1));
    }
}
