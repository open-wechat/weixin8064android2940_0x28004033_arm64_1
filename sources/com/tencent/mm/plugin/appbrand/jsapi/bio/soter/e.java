package com.tencent.mm.plugin.appbrand.jsapi.bio.soter;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class e extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 276;
    public static final String NAME = "checkIsSupportSoterAuthentication";

    /* renamed from: g */
    public JsApiCheckIsSupportSoterAuthentication$GetIsSupportSoterTask f75432g = null;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.JsApiCheckIsSupportSoterAuthentication", "hy: subapp start do check is support soter authentication", null);
        this.f75432g = new JsApiCheckIsSupportSoterAuthentication$GetIsSupportSoterTask(lVar, i16, this);
        this.f75432g.d();
    }
}
