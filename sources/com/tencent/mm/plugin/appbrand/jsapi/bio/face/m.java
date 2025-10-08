package com.tencent.mm.plugin.appbrand.jsapi.bio.face;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m extends d {
    public static final int CTRL_INDEX = 1509;
    public static final String NAME = "startLivenessDetection";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bio.face.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f76531e = false;
        super.A(lVar, jSONObject, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bio.face.d
    public String E() {
        return NAME;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bio.face.d
    public int F() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bio.face.d
    public boolean H() {
        return false;
    }
}
