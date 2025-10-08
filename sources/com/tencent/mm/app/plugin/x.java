package com.tencent.mm.app.plugin;

import android.content.DialogInterface;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f51112d;

    /* renamed from: e */
    public final /* synthetic */ URISpanHandlerSet.DeeplinkUriSpanHandler f51113e;

    public x(URISpanHandlerSet.DeeplinkUriSpanHandler deeplinkUriSpanHandler, String str) {
        this.f51113e = deeplinkUriSpanHandler;
        this.f51112d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String str = this.f51112d;
        m2.j("MicroMsg.URISpanHandlerSet", "AppBrandServiceHelper switchTo to receive msg for username %s", str);
        qw4.c0.d(URISpanHandlerSet.this.f50999a, str, true);
    }
}
