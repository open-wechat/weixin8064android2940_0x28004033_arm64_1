package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f77276d;

    /* renamed from: e */
    public final /* synthetic */ y2 f77277e;

    public x2(y2 y2Var, ArrayList arrayList) {
        this.f77277e = y2Var;
        this.f77276d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        b3 b3Var = this.f77277e.f77296h;
        JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = b3Var.f76884e;
        jsApiChooseImage$ChooseResult.f76802d = -1;
        jsApiChooseImage$ChooseResult.f76803e = this.f77276d;
        b3Var.finishProcess(jsApiChooseImage$ChooseResult);
    }
}
