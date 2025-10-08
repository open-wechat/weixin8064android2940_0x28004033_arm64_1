package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;
import wq4.cr3;

/* loaded from: classes8.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.model.d1 f175096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f175097e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cr3 f175098f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f175099g;

    public k(r rVar, com.tencent.mm.plugin.webview.model.d1 d1Var, int i16, cr3 cr3Var) {
        this.f175099g = rVar;
        this.f175096d = d1Var;
        this.f175097e = i16;
        this.f175098f = cr3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.webview.JSVerifyHelper", "showDlgForJSVerify click ok", null);
        this.f175099g.a(this.f175096d, this.f175097e, this.f175098f);
    }
}
