package com.tencent.mm.plugin.appbrand.launching;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class jc implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f79843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oc f79844e;

    public jc(oc ocVar, String str) {
        this.f79844e = ocVar;
        this.f79843d = str;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeAppLauncher", "openBusinessViewByWebView, user canceled", null);
        this.f79844e.f79992d = true;
        com.tencent.mm.plugin.appbrand.jsapi.fakenative.z.e(this.f79843d, null, -3);
    }
}
