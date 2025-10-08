package com.tencent.mm.plugin.appbrand.app;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i9 implements Runnable {
    public i9(h9 h9Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject = h21.t2.f258374a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreAppBrand", "asynchronous initialization WAGameTagConfigHelper", null);
    }
}
