package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 214;
    public static final String NAME = "checkIsSupportFacialRecognition";

    /* renamed from: g */
    public JsApiCheckIsSupportFaceDetect$GetIsSupportFaceTask f75402g = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiCheckIsSupportFaceDetect", "hy: subapp start do check is support face detect", null);
        this.f75402g = new JsApiCheckIsSupportFaceDetect$GetIsSupportFaceTask(lVar, i16, this);
        this.f75402g.d();
    }
}
