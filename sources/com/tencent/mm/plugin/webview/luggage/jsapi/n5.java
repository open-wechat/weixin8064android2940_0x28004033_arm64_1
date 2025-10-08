package com.tencent.mm.plugin.webview.luggage.jsapi;

import java.util.HashMap;

/* loaded from: classes12.dex */
public class n5 implements g6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f172377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l6 f172378b;

    public n5(o5 o5Var, zc.b bVar, l6 l6Var) {
        this.f172377a = bVar;
        this.f172378b = l6Var;
    }

    public void a(boolean z16, HashMap map) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadMediaFile", "sucess = %b", Boolean.valueOf(z16));
        zc.b bVar = this.f172377a;
        if (z16) {
            bVar.d(map);
        } else {
            bVar.c("fail", null);
        }
        l6 l6Var = this.f172378b;
        l6Var.f172354a = null;
        l6Var.f172355b = null;
        l6Var.f172356c = null;
        l6Var.f172357d = null;
        l6Var.f172359f = null;
    }
}
