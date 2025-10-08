package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.DecimalFormat;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e6 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 732;
    public static final String NAME = "getVideoInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws Throwable {
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetVideoInfo", "fail:internal error", null);
            return;
        }
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetVideoInfo", "fail:data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        if (lVar.getFileSystem() == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetVideoInfo", "fail:file system is null", null);
            lVar.a(i16, o("fail:internal error"));
            return;
        }
        String strOptString = jSONObject.optString("src");
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetVideoInfo", "fail:data src is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        if (!strOptString.startsWith("wxfile://")) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetVideoInfo", "fail:src path not supported", null);
            lVar.a(i16, o("fail:src path not be supported"));
            return;
        }
        com.tencent.mm.vfs.r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(strOptString);
        if (absoluteFile == null) {
            lVar.a(i16, o("fail:file doesn't exist"));
            return;
        }
        o7 o7VarC = p7.c(absoluteFile.o());
        if (o7VarC == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetVideoInfo", "fail:videoInfo is null", null);
            lVar.a(i16, o("fail:can't get info from video file"));
            return;
        }
        int i17 = o7VarC.f77131a;
        String str = i17 != 90 ? i17 != 180 ? i17 != 270 ? "up" : "left" : "down" : "right";
        HashMap map = new HashMap(8);
        map.put("orientation", str);
        map.put("type", o7VarC.f77132b);
        map.put("duration", Float.valueOf(x8.B1(new DecimalFormat("#.#").format((o7VarC.f77133c * 1.0f) / 1000.0f))));
        map.put("size", Integer.valueOf(Math.round((o7VarC.f77134d * 1.0f) / 1024.0f)));
        map.put("height", Integer.valueOf(o7VarC.f77136f));
        map.put("width", Integer.valueOf(o7VarC.f77135e));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, Integer.valueOf(Math.round((o7VarC.f77137g * 1.0f) / 1000.0f)));
        map.put(V2TXJSAdapterConstants.PUSHER_KEY_FPS, Float.valueOf(o7VarC.f77138h));
        lVar.a(i16, r("ok", map));
    }
}
