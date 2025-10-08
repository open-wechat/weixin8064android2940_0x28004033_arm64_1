package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ge extends f {
    public static final int CTRL_INDEX = 323;
    public static final String NAME = "uploadWeRunData";

    /* renamed from: g, reason: collision with root package name */
    public JsApiUploadWeRunData$UploadMiniAppStepTask f76478g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject != null) {
            C(this, lVar, i16, jSONObject.optInt(TPReportKeys.Common.COMMON_STEP), false);
        } else {
            lVar.a(i16, o("fail:data is null"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadWeRunData", "data is null", null);
        }
    }

    public void C(j0 j0Var, l lVar, int i16, int i17, boolean z16) {
        if (i17 <= 0) {
            lVar.a(i16, j0Var.o("fail:step invalid"));
        } else {
            this.f76478g = new JsApiUploadWeRunData$UploadMiniAppStepTask(j0Var, lVar, i16, i17, z16);
            this.f76478g.d();
        }
    }
}
