package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes10.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b3 f76866e;

    public a3(b3 b3Var, String str) {
        this.f76866e = b3Var;
        this.f76865d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "take photo, result[%s]", this.f76865d);
        com.tencent.mm.sdk.platformtools.x3.h(new z2(this));
    }
}
