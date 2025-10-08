package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 640;
    public static final String NAME = "requestSubscribeMessage";

    /* renamed from: g */
    public static final n f77496g = new n(null);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        x xVar = (x) lVar;
        m2.j("JsApiRequestSubscribeMessage", "JsApiRequestSubscribeMessage invoked", null);
        if (jSONObject == null) {
            kotlin.jvm.internal.o.d(xVar);
            xVar.a(i16, o("fail:invalid data"));
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("tmplIds");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        n nVar = f77496g;
        if (length == 0) {
            kotlin.jvm.internal.o.d(xVar);
            nVar.a(xVar, this, i16, "fail:TmplIds can't be empty", null, 10001);
            return;
        }
        try {
            int length2 = jSONArray.length();
            for (int i17 = 0; i17 < length2; i17++) {
                Object obj = jSONArray.get(i17);
                if (!(obj instanceof String)) {
                    kotlin.jvm.internal.o.d(xVar);
                    nVar.a(xVar, this, i16, "fail:Invalid template id", null, CodecError.CONFIG_SURFACE_NOT_VALID);
                    return;
                }
                arrayList.add(obj);
            }
            kotlin.jvm.internal.o.d(xVar);
            String username = xVar.getRuntime().a0().f28810x;
            kotlin.jvm.internal.o.f(username, "username");
            String appId = xVar.getRuntime().a0().f72848d;
            kotlin.jvm.internal.o.f(appId, "appId");
            new JsApiRequestSubscribeMessage$SubscribeMsgTask(username, appId, xVar.getRuntime().a0().f28816z, arrayList, 0, this, xVar, i16).b();
        } catch (JSONException unused) {
            kotlin.jvm.internal.o.d(xVar);
            xVar.a(i16, o("fail:invalid data"));
        }
    }
}
