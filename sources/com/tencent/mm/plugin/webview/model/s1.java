package com.tencent.mm.plugin.webview.model;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class s1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f173040d;

    public s1(h2 h2Var) {
        this.f173040d = h2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "doOauthAuthorize user cancel", null);
        ((com.tencent.mm.plugin.webview.core.n2) this.f173040d).a();
    }
}
