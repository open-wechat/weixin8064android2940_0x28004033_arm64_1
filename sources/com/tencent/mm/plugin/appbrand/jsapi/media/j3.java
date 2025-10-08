package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class j3 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77036a;

    /* renamed from: b */
    public final /* synthetic */ int f77037b;

    /* renamed from: c */
    public final /* synthetic */ x3 f77038c;

    public j3(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77038c = x3Var;
        this.f77036a = lVar;
        this.f77037b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        JSONArray jSONArray;
        JsApiChooseMedia$ChooseResult jsApiChooseMedia$ChooseResult = (JsApiChooseMedia$ChooseResult) appBrandProxyUIProcessTask$ProcessResult;
        x3.f77278h = false;
        if (jsApiChooseMedia$ChooseResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, onReceiveResult result is null", null);
            this.f77036a.a(this.f77037b, this.f77038c.o("fail"));
            return;
        }
        int i16 = jsApiChooseMedia$ChooseResult.f76817d;
        if (i16 != -1) {
            if (i16 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, onReceiveResult", null);
                this.f77036a.a(this.f77037b, this.f77038c.o("fail"));
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, onReceiveResult user cancel", null);
                this.f77036a.a(this.f77037b, this.f77038c.o("fail:cancel"));
                return;
            }
        }
        String str = jsApiChooseMedia$ChooseResult.f76818e;
        try {
            jSONArray = new JSONArray(jsApiChooseMedia$ChooseResult.f76819f);
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "parse:%s err", null);
            jSONArray = null;
        }
        if (jSONArray == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "chooseMedia fail, onReceiveResult localIds is null", null);
            this.f77036a.a(this.f77037b, this.f77038c.o("fail"));
            return;
        }
        HashMap map = new HashMap();
        map.put("type", str);
        map.put("tempFiles", jSONArray);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMedia ok, type:%s, localIds:%s", str, jSONArray);
        this.f77036a.a(this.f77037b, this.f77038c.r("ok", map));
    }
}
