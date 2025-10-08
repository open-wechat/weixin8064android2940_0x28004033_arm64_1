package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObject;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class k2 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77056a;

    /* renamed from: b */
    public final /* synthetic */ int f77057b;

    /* renamed from: c */
    public final /* synthetic */ c3 f77058c;

    public k2(c3 c3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f77058c = c3Var;
        this.f77056a = lVar;
        this.f77057b = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        JsApiChooseImage$ChooseResult jsApiChooseImage$ChooseResult = (JsApiChooseImage$ChooseResult) appBrandProxyUIProcessTask$ProcessResult;
        if (this.f77056a.getAppId() != null) {
            com.tencent.mm.plugin.appbrand.i6.a(this.f77056a.getAppId()).f73910f = false;
        }
        if (jsApiChooseImage$ChooseResult == null) {
            this.f77056a.a(this.f77057b, this.f77058c.o("fail"));
            return;
        }
        int i16 = jsApiChooseImage$ChooseResult.f76802d;
        if (i16 != -1) {
            if (i16 != 0) {
                this.f77056a.a(this.f77057b, this.f77058c.o("fail"));
                return;
            } else {
                this.f77056a.a(this.f77057b, this.f77058c.o("cancel"));
                return;
            }
        }
        ArrayList arrayList = jsApiChooseImage$ChooseResult.f76803e;
        String string = null;
        if (x8.L0(arrayList)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "onActivityResult, result list is null or nil", null);
            this.f77056a.a(this.f77057b, this.f77058c.o("fail"));
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AppBrandLocalMediaObject appBrandLocalMediaObject = (AppBrandLocalMediaObject) it.next();
            if (appBrandLocalMediaObject != null && !x8.K0(appBrandLocalMediaObject.f71700d)) {
                arrayList2.add(appBrandLocalMediaObject.f71700d);
                arrayList3.add(Long.valueOf(appBrandLocalMediaObject.f71705i));
                arrayList4.add(appBrandLocalMediaObject.f71701e);
            }
        }
        if (arrayList2.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseImage", "data is null", null);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                jSONArray.put(arrayList2.get(i17));
            }
            string = jSONArray.toString();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseImage", "onActivityResult, localIds json list string = %s", string);
        HashMap map = new HashMap(1);
        map.put("tempFilePaths", c3.C(arrayList2));
        map.put("tempFileSizes", c3.C(arrayList3));
        if (vs4.c.a()) {
            map.put("__realPaths", c3.C(arrayList4));
        }
        this.f77056a.a(this.f77057b, this.f77058c.r("ok", map));
    }
}
