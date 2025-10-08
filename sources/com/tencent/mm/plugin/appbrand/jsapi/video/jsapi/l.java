package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import android.view.View;
import c71.s1;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l extends c41.f {
    private static final int CTRL_INDEX = 7;
    public static final String NAME = "removeVideoPlayer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("videoPlayerId", 0);
    }

    @Override // c41.f
    public boolean J(t tVar, int i16, View view, JSONObject jSONObject) {
        s1 s1Var = new s1(i16);
        m2.j("MicroMsg.JsApiRemoveVideoPlayer", "%s onRemoveView, data: %s", s1Var, jSONObject);
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiRemoveVideoPlayer", "%s view is not a instance of CoverViewContainer", s1Var);
            return false;
        }
        AppBrandVideoView appBrandVideoView = (AppBrandVideoView) ((CoverViewContainer) view).d(AppBrandVideoView.class);
        if (appBrandVideoView == null) {
            m2.s("MicroMsg.JsApiRemoveVideoPlayer", "%s view not AppBrandVideoView", s1Var);
            return false;
        }
        x3.h(new k(this, appBrandVideoView));
        return true;
    }
}
