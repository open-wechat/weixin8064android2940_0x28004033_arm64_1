package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public class f implements f0 {

    /* renamed from: a */
    public final /* synthetic */ g f76716a;

    public f(g gVar) {
        this.f76716a = gVar;
    }

    @Override // i40.f0
    public void fail() {
        m2.j("MicroMsg.JsApiOpenLiteApp", "jsApiOpenLiteApp fail", null);
        g gVar = this.f76716a;
        gVar.f76718e.a(gVar.f76719f, gVar.f76722i.o("fail"));
    }

    @Override // i40.f0
    public void success() {
        m2.j("MicroMsg.JsApiOpenLiteApp", "jsApiOpenLiteApp success. forcePortrait:%b openType:%d", Boolean.valueOf(this.f76716a.f76722i.f76733i), Integer.valueOf(this.f76716a.f76720g.f266628i));
        g gVar = this.f76716a;
        if (gVar.f76722i.f76733i && gVar.f76720g.f266628i == 1) {
            ((Activity) gVar.f76721h).setRequestedOrientation(1);
        }
        g gVar2 = this.f76716a;
        gVar2.f76718e.a(gVar2.f76719f, gVar2.f76722i.o("ok"));
        o oVar = this.f76716a.f76722i;
        if (oVar.f76731g) {
            u0 u0Var = t0.f344539d;
            h hVar = new h(oVar);
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(hVar, 1000L, false);
        }
    }
}
