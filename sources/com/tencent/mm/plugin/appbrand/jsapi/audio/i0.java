package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class i0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = 1318;
    public static final String NAME = "getTingAudioState";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l service, JSONObject data) throws JSONException {
        String mErrorMsg;
        String strConcat;
        String str;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        String appId = service.getAppId();
        JsApiGetTingAudioState$GetTingAudioStateTask jsApiGetTingAudioState$GetTingAudioStateTask = new JsApiGetTingAudioState$GetTingAudioStateTask();
        jsApiGetTingAudioState$GetTingAudioStateTask.R(appId);
        if (!jsApiGetTingAudioState$GetTingAudioStateTask.e()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiGetTingAudioState", "getTingAudioState fail", null);
            strConcat = TextUtils.isEmpty(null) ? "fail" : null;
            str = strConcat != null ? strConcat : "";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            String strU = u(str, jSONObject);
            kotlin.jvm.internal.o.f(strU, "makeReturnJson(...)");
            return strU;
        }
        HashMap map = new HashMap();
        map.put("duration", Double.valueOf(jsApiGetTingAudioState$GetTingAudioStateTask.getDuration()));
        map.put("currentTime", Double.valueOf(jsApiGetTingAudioState$GetTingAudioStateTask.getCurrentTime()));
        map.put("paused", Boolean.valueOf(jsApiGetTingAudioState$GetTingAudioStateTask.getPaused() == 1));
        map.put("buffered", Double.valueOf(jsApiGetTingAudioState$GetTingAudioStateTask.getBuffered()));
        map.put("src", jsApiGetTingAudioState$GetTingAudioStateTask.getSrc());
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, jsApiGetTingAudioState$GetTingAudioStateTask.getCom.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever.METADATA_KEY_TITLE java.lang.String());
        map.put("epname", jsApiGetTingAudioState$GetTingAudioStateTask.getEpname());
        map.put("singer", jsApiGetTingAudioState$GetTingAudioStateTask.getSinger());
        map.put("coverImgUrl", jsApiGetTingAudioState$GetTingAudioStateTask.getCoverImgUrl());
        map.put("webUrl", jsApiGetTingAudioState$GetTingAudioStateTask.getWebUrl());
        map.put("protocol", jsApiGetTingAudioState$GetTingAudioStateTask.getProtocol() == null ? "" : jsApiGetTingAudioState$GetTingAudioStateTask.getProtocol());
        map.put("startTime", Integer.valueOf(jsApiGetTingAudioState$GetTingAudioStateTask.getStartTime()));
        map.put("songLyric", jsApiGetTingAudioState$GetTingAudioStateTask.getSongLyric());
        map.put("playbackRate", Double.valueOf(jsApiGetTingAudioState$GetTingAudioStateTask.getPlaybackRate()));
        if (TextUtils.isEmpty(jsApiGetTingAudioState$GetTingAudioStateTask.getMErrorMsg())) {
            mErrorMsg = "";
        } else {
            mErrorMsg = jsApiGetTingAudioState$GetTingAudioStateTask.getMErrorMsg();
            kotlin.jvm.internal.o.d(mErrorMsg);
        }
        if (!jsApiGetTingAudioState$GetTingAudioStateTask.getError()) {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            String strT = t("ok", map);
            kotlin.jvm.internal.o.d(strT);
            return strT;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiGetTingAudioState", "getTingAudioState fail, err:".concat(mErrorMsg), null);
        strConcat = TextUtils.isEmpty(null) ? "fail:".concat(mErrorMsg) : null;
        str = strConcat != null ? strConcat : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        String strU2 = u(str, jSONObject2);
        kotlin.jvm.internal.o.d(strU2);
        return strU2;
    }
}
