package com.tencent.mm.plugin.appbrand.jsapi;

import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class h4 extends f {

    @Deprecated
    public static final int CTRL_INDEX = 410;

    @Deprecated
    public static final String NAME = "batchGetContact";

    static {
        new t3(null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        if (yVar == null) {
            return;
        }
        if (jSONObject == null) {
            yVar.a(i16, o("fail:invalid data"));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("appIds");
        if (jSONArrayOptJSONArray != null) {
            LinkedList linkedList = new LinkedList();
            int length = jSONArrayOptJSONArray.length();
            int i17 = 0;
            while (true) {
                String string = null;
                if (i17 >= length) {
                    break;
                }
                Object objOpt = jSONArrayOptJSONArray.opt(i17);
                if (objOpt != null && !kotlin.jvm.internal.o.b(JSONObject.NULL, objOpt)) {
                    string = objOpt.toString();
                }
                if (!(string == null || string.length() == 0)) {
                    linkedList.add(string);
                }
                i17++;
            }
            if (linkedList.isEmpty()) {
                linkedList = null;
            }
            if (linkedList != null) {
                String string2 = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                com.tencent.mm.plugin.appbrand.networking.c0 c0Var = (com.tencent.mm.plugin.appbrand.networking.c0) yVar.B(com.tencent.mm.plugin.appbrand.networking.c0.class);
                if (c0Var == null) {
                    yVar.a(i16, o("fail:internal error"));
                    return;
                }
                WeakReference weakReference = new WeakReference(yVar);
                f4 f4Var = new f4(weakReference, i16, this, string2);
                com.tencent.mm.sdk.platformtools.m2.j("Luggage.FULL.JsApiBatchGetContact", "Loader(" + i16 + ").load(), hostWxaAppId[" + yVar.getAppId() + "], eventCallbackId[" + string2 + "] appIds[" + ym5.l.i(linkedList.iterator(), ",") + ']', null);
                String appId = yVar.getAppId();
                kotlin.jvm.internal.o.f(appId, "getAppId(...)");
                ((rd5.t0) rd5.t0.f344539d).g(new x3(new a4(appId, i16, linkedList, c0Var), new e4(i16, weakReference, this), new b4(i16, f4Var), new d4(i16, weakReference, string2), new c4(i16, f4Var, weakReference, string2)));
                return;
            }
        }
        yVar.a(i16, o("fail:appIds is empty"));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
