package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class d4 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76924a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76925b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o4 f76926c;

    public d4(o4 o4Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f76926c = o4Var;
        this.f76924a = lVar;
        this.f76925b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        JsApiChooseMultiMedia$ChooseResult jsApiChooseMultiMedia$ChooseResult = (JsApiChooseMultiMedia$ChooseResult) appBrandProxyUIProcessTask$ProcessResult;
        o4 o4Var = this.f76926c;
        int i16 = this.f76925b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76924a;
        if (jsApiChooseMultiMedia$ChooseResult == null) {
            lVar.a(i16, o4Var.o("fail"));
            return;
        }
        int i17 = jsApiChooseMultiMedia$ChooseResult.f76833d;
        if (i17 != -1) {
            if (i17 != 0) {
                lVar.a(i16, o4Var.o("fail"));
                return;
            } else {
                lVar.a(i16, o4Var.o("cancel"));
                return;
            }
        }
        HashMap map = new HashMap();
        try {
            map.put("tempFiles", new JSONArray(jsApiChooseMultiMedia$ChooseResult.f76834e));
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMultiMedia", "err tempFiles json object create", null);
        }
        lVar.a(i16, o4Var.r("ok", map));
    }
}
