package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l6 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f76573d;

    /* renamed from: e */
    public final /* synthetic */ int f76574e;

    /* renamed from: f */
    public final /* synthetic */ m6 f76575f;

    public l6(com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, m6 m6Var) {
        this.f76573d = t8Var;
        this.f76574e = i16;
        this.f76575f = m6Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        JsApiGetWeAppNewTipsInfo$NewTipInfo jsApiGetWeAppNewTipsInfo$NewTipInfo = (JsApiGetWeAppNewTipsInfo$NewTipInfo) obj;
        m6 m6Var = this.f76575f;
        int i16 = this.f76574e;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f76573d;
        if (jsApiGetWeAppNewTipsInfo$NewTipInfo == null) {
            m6Var.getClass();
            String str = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 107);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, m6Var.u(str, jSONObject));
            return;
        }
        HashMap map = new HashMap();
        int i17 = jsApiGetWeAppNewTipsInfo$NewTipInfo.f74110d;
        map.put("showType", Integer.valueOf(i17));
        String str3 = jsApiGetWeAppNewTipsInfo$NewTipInfo.f74111e;
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str3);
        map.put("iconUrl", jsApiGetWeAppNewTipsInfo$NewTipInfo.f74112f);
        int i18 = jsApiGetWeAppNewTipsInfo$NewTipInfo.f74113g;
        map.put("tipsId", Integer.valueOf(i18));
        String str4 = jsApiGetWeAppNewTipsInfo$NewTipInfo.f74114h;
        map.put("uniqueId", str4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWeAppNewTipsInfo", "showType:%d, title%s, tipsId:%d, uniqueId:%s", Integer.valueOf(i17), str3, Integer.valueOf(i18), str4);
        m6Var.getClass();
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        t8Var.a(i16, m6Var.t("ok", map));
    }
}
