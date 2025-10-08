package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d4 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiReleaseKeepAlive", "appId:%s", str);
        LiteAppCenter.releaseKeepAlive(str, this.f134946e.f335423a);
        this.f134947f.b();
    }
}
