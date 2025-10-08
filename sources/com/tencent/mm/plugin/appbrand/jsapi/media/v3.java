package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f77247d;

    public v3(w3 w3Var) {
        this.f77247d = w3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "cancel show the progress dialog and finish progress", null);
        w3 w3Var = this.f77247d;
        w3Var.f77258d.f76817d = 0;
        w3Var.finishProcess(w3Var.f77258d);
    }
}
