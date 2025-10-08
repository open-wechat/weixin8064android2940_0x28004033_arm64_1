package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class w2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f77257d;

    public w2(b3 b3Var) {
        this.f77257d = b3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        b3 b3Var = this.f77257d;
        JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = b3Var.f76884e;
        jsApiChooseImage$ChooseResult.f76802d = 0;
        b3Var.finishProcess(jsApiChooseImage$ChooseResult);
    }
}
