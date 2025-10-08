package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 276;
    public static final String NAME = "checkIsSupportSoterAuthentication";

    /* renamed from: g */
    public JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask f75435g = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiLuggageCheckIsSupportSoterAuthentication", "hy: subapp start do check is support soter authentication", null);
        this.f75435g = new JsApiLuggageCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(lVar, i16, this);
        this.f75435g.d();
    }
}
