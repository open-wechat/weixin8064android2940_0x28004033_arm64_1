package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalVideoObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class q4 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77157a;

    /* renamed from: b */
    public final /* synthetic */ int f77158b;

    /* renamed from: c */
    public final /* synthetic */ y4 f77159c;

    public q4(y4 y4Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77159c = y4Var;
        this.f77157a = lVar;
        this.f77158b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        JsApiChooseVideo$ChooseResult jsApiChooseVideo$ChooseResult = (JsApiChooseVideo$ChooseResult) appBrandProxyUIProcessTask$ProcessResult;
        y4 y4Var = this.f77159c;
        int i16 = this.f77158b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77157a;
        if (jsApiChooseVideo$ChooseResult == null) {
            lVar.a(i16, y4Var.o("fail"));
            return;
        }
        int i17 = jsApiChooseVideo$ChooseResult.f76840d;
        if (i17 != -1) {
            if (i17 != 0) {
                lVar.a(i16, y4Var.o("fail"));
                return;
            } else {
                lVar.a(i16, y4Var.o("cancel"));
                return;
            }
        }
        AppBrandLocalVideoObject appBrandLocalVideoObject = jsApiChooseVideo$ChooseResult.f76841e;
        if (appBrandLocalVideoObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseVideo", "choose result code is OK but videoObj null", null);
            lVar.a(i16, y4Var.o("fail"));
            return;
        }
        HashMap map = new HashMap();
        map.put("tempFilePath", appBrandLocalVideoObject.f71700d);
        map.put("duration", Integer.valueOf(appBrandLocalVideoObject.f71710n));
        map.put("size", Long.valueOf(appBrandLocalVideoObject.f71711o));
        map.put("height", Integer.valueOf(appBrandLocalVideoObject.f71713q));
        map.put("width", Integer.valueOf(appBrandLocalVideoObject.f71712p));
        lVar.a(i16, y4Var.r("ok", map));
    }
}
