package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 46;
    public static final String NAME = "getMusicPlayerState";

    /* renamed from: g, reason: collision with root package name */
    public JsApiGetMusicPlayerState$GetMusicPlayerState f74730g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        JsApiGetMusicPlayerState$GetMusicPlayerState jsApiGetMusicPlayerState$GetMusicPlayerState = new JsApiGetMusicPlayerState$GetMusicPlayerState(this, lVar, i16);
        this.f74730g = jsApiGetMusicPlayerState$GetMusicPlayerState;
        jsApiGetMusicPlayerState$GetMusicPlayerState.f74545i = lVar.getAppId();
        this.f74730g.d();
    }
}
