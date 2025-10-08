package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import wq4.fv;

/* loaded from: classes4.dex */
public class zf implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.modelbase.f f188409d;

    /* renamed from: e */
    public final /* synthetic */ ag f188410e;

    public zf(ag agVar, com.tencent.mm.modelbase.f fVar) {
        this.f188410e = agVar;
        this.f188409d = fVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Activity activityG = this.f188410e.f186989b.f186947d.g();
        String str = ((fv) this.f188409d.f66523d).f399414g.f398507f;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", true);
        intent.putExtra("allow_mix_content_mode", false);
        oq4.l.j(activityG, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }
}
