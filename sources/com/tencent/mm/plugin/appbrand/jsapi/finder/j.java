package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "fetchSendingAndFailProfileFeed";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        m2.j("MicroMsg.Finder.JsApiFetchSendingAndFailProfileFeed", "JsApiFetchSendingAndFailProfileFeed", null);
        new JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask(i16, (t8) lVar).d();
    }
}
