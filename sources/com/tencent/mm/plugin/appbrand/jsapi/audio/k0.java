package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.tav.core.AssetExtension;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 297;
    public static final String NAME = "operateAudio";

    /* renamed from: g, reason: collision with root package name */
    public y1 f74776g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String appId = lVar.getAppId();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) x91.a.f421571d;
        if (!(!concurrentHashMap.containsKey(appId) ? false : ((Boolean) concurrentHashMap.get(appId)).booleanValue())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiOperateAudio", "can't do operateAudio, App is paused or background", null);
            lVar.a(i16, o("fail:App is paused or background"));
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiOperateAudio", "operateAudio data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiOperateAudio", "operateAudio appId:%s, data:%s", lVar.getAppId(), jSONObject.toString());
        String strOptString = jSONObject.optString("audioId");
        int iOptInt = jSONObject.optInt("currentTime", 0);
        String strOptString2 = jSONObject.optString("operationType");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiOperateAudio", "audioId is empty", null);
            lVar.a(i16, o("fail:audioId is empty"));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiOperateAudio", "operationType is empty", null);
            lVar.a(i16, o("fail:operationType is empty"));
            return;
        }
        if (this.f74776g == null) {
            this.f74776g = new y1(lVar);
        }
        this.f74776g.f74851e = lVar.getAppId();
        this.f74776g.c();
        j0 j0Var = new j0(this, lVar, i16);
        j0Var.f74744g = lVar.getAppId();
        j0Var.f74745h = strOptString;
        j0Var.f74747m = iOptInt;
        j0Var.f74746i = strOptString2;
        if (strOptString2.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
            long j16 = 0;
            long jOptLong = jSONObject.optLong(AppMeasurement.Param.TIMESTAMP, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jOptLong > 0 && jOptLong < jCurrentTimeMillis) {
                j16 = jCurrentTimeMillis - jOptLong;
            }
            j0Var.f74752r = j16;
            j0Var.f74753s = jCurrentTimeMillis;
        }
        x91.b bVar = (x91.b) ((ConcurrentHashMap) x91.a.f421568a).get(strOptString);
        if (bVar != null) {
            j0Var.f74748n = bVar.f421573b;
            j0Var.f74749o = bVar.f421572a;
            j0Var.f74751q = bVar.f421574c;
        }
        j0Var.f74750p = com.tencent.mm.app.z.f51272c;
        j0Var.c();
    }
}
