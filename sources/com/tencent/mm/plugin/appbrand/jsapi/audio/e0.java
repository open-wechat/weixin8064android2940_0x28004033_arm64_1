package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class e0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {
    public static final int CTRL_INDEX = 159;
    public static final String NAME = "getBackgroundAudioState";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        String appId = lVar.getAppId();
        JsApiGetBackgroundAudioState$GetBackgroundAudioStateTask jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask = new JsApiGetBackgroundAudioState$GetBackgroundAudioStateTask();
        jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74524f = appId;
        if (!jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.e()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetBackgroundAudioState", "getBackgroundAudioState fail", null);
            return o("fail");
        }
        HashMap map = new HashMap();
        map.put("duration", Double.valueOf(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74525g));
        map.put("currentTime", Double.valueOf(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74526h));
        map.put("paused", Boolean.valueOf(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74527i == 1));
        map.put("buffered", Double.valueOf(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74528m));
        map.put("src", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74529n);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74530o);
        map.put("epname", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74531p);
        map.put("singer", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74532q);
        map.put("coverImgUrl", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74533r);
        map.put("webUrl", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74534s);
        String str = jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74535t;
        if (str == null) {
            str = "";
        }
        map.put("protocol", str);
        map.put("startTime", Integer.valueOf(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74536u / 1000));
        map.put("songLyric", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74537v);
        map.put("playbackRate", Double.valueOf(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74538w));
        map.put("referrerPolicy", jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74539x);
        String str2 = TextUtils.isEmpty(jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74541z) ? "" : jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74541z;
        if (!jsApiGetBackgroundAudioState$GetBackgroundAudioStateTask.f74540y) {
            return r("ok", map);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetBackgroundAudioState", "getBackgroundAudioState fail, err:%s", str2);
        return o("fail:" + str2);
    }
}
