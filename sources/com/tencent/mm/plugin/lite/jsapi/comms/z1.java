package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jg3;

/* loaded from: classes6.dex */
public class z1 implements e65.f {

    /* renamed from: a */
    public final /* synthetic */ a2 f135222a;

    public z1(a2 a2Var) {
        this.f135222a = a2Var;
    }

    @Override // e65.f
    public void a(Object obj) throws JSONException {
        jg3 jg3Var = (jg3) obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", jg3Var.f402355e);
            jSONObject.put("avatarUrl", jg3Var.f402360m);
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, jg3Var.f402358h);
            jSONObject.put("userName", jg3Var.f402359i);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, jg3Var.f402361n);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiFetchQRCodeInfo", e16.toString(), null);
        }
        this.f135222a.f134947f.d(jSONObject, false);
    }
}
