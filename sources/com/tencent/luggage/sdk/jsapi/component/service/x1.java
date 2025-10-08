package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.plugin.appbrand.jsapi.jf;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class x1 extends jf {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.jf
    public void a(JSONObject config) throws JSONException {
        kotlin.jvm.internal.o.g(config, "config");
        super.a(config);
        try {
            config.put("isIsolateContext", Boolean.TRUE);
        } catch (Exception e16) {
            m2.n("MicroMsg.WASnapshotConfigProvider", e16, "put with key(isIsolateContext)", new Object[0]);
        }
    }
}
