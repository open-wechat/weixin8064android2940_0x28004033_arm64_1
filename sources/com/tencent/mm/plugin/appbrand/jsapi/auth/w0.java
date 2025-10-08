package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class w0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f75300d;

    public w0(x0 x0Var) {
        this.f75300d = x0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        JsApiAuthorize$AuthorizeTask jsApiAuthorize$AuthorizeTask = this.f75300d.f75310d;
        jsApiAuthorize$AuthorizeTask.f74867f.F(jsApiAuthorize$AuthorizeTask.f74868g, jsApiAuthorize$AuthorizeTask.f74870i, "fail:risk intercepted", jsApiAuthorize$AuthorizeTask.z());
    }
}
