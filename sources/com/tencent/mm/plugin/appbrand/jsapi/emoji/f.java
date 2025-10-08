package com.tencent.mm.plugin.appbrand.jsapi.emoji;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1269;
    public static final String NAME = "openSingleStickerView";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiOpenSingleStickerView", "data:%s", jSONObject);
        String strOptString = jSONObject.optString("md5");
        String strOptString2 = jSONObject.optString("emojiInfoBuf");
        if (x8.K0(strOptString) && x8.K0(strOptString2)) {
            m2.e("MicroMsg.JsApiOpenSingleStickerView", "md5 or emojiInfoBuf is empty", null);
            t8Var.a(i16, o("fail:invalid data"));
            return;
        }
        JsApiOpenSingleStickerView$OpenEmojiSinglePageRequest jsApiOpenSingleStickerView$OpenEmojiSinglePageRequest = new JsApiOpenSingleStickerView$OpenEmojiSinglePageRequest();
        jsApiOpenSingleStickerView$OpenEmojiSinglePageRequest.f76080d = jSONObject.toString();
        a aVar = new a(this, t8Var, i16);
        Activity activityP0 = t8Var.p0();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activityP0, AppBrandProcessProxyUI.class, jsApiOpenSingleStickerView$OpenEmojiSinglePageRequest, aVar, null);
    }
}
