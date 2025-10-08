package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class k4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f77064d;

    public k4(m4 m4Var) {
        this.f77064d = m4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "cancel show the progress dialog and finish progress", null);
        m4 m4Var = this.f77064d;
        JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult = m4Var.f77086e;
        jsApiChooseMultiMedia$ChooseResult.f76833d = 0;
        m4Var.finishProcess(jsApiChooseMultiMedia$ChooseResult);
    }
}
