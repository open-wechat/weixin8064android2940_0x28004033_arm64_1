package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class y4 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 36;
    public static final String NAME = "chooseVideo";

    /* renamed from: g, reason: collision with root package name */
    public static volatile boolean f77299g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean zA;
        if (f77299g) {
            lVar.a(i16, o("cancel"));
            return;
        }
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            lVar.a(i16, o("fail"));
            return;
        }
        JsApiChooseVideo$ChooseRequest jsApiChooseVideo$ChooseRequest = new JsApiChooseVideo$ChooseRequest();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sourceType");
        String strOptString = jSONObject.optString("maxDuration");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "doChooseVideo sourceType = %s, maxDuration = %s", jSONArrayOptJSONArray, strOptString);
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            jsApiChooseVideo$ChooseRequest.f76837f = true;
            jsApiChooseVideo$ChooseRequest.f76838g = true;
        } else {
            jsApiChooseVideo$ChooseRequest.f76837f = jSONArrayOptJSONArray.toString().contains("camera");
            jsApiChooseVideo$ChooseRequest.f76838g = jSONArrayOptJSONArray.toString().contains(FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        }
        jsApiChooseVideo$ChooseRequest.f76839h = jSONObject.optBoolean("compressed", true);
        if (jsApiChooseVideo$ChooseRequest.f76837f) {
            ib1.e1.a(lVar.getAppId(), new r4(this, lVar, jSONObject, i16));
            Context context2 = lVar.getContext();
            if (context2 == null || !(context2 instanceof Activity)) {
                lVar.a(i16, o("fail"));
                zA = false;
            } else {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                zA = pp4.u.a((Activity) context2, "android.permission.CAMERA", 115, "", "");
                if (zA) {
                    ib1.e1.c(lVar.getAppId());
                }
            }
            if (!zA) {
                return;
            }
        }
        f77299g = true;
        com.tencent.mm.plugin.appbrand.x0.a(lVar.getAppId(), new p4(this, lVar));
        jsApiChooseVideo$ChooseRequest.f76836e = x8.O(strOptString, 60);
        jsApiChooseVideo$ChooseRequest.f76835d = lVar.getAppId();
        com.tencent.mm.plugin.appbrand.ipc.d.b(context, jsApiChooseVideo$ChooseRequest, new q4(this, lVar, i16));
    }
}
