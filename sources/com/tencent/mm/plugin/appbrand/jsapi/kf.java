package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class kf {
    public kf(kotlin.jvm.internal.i iVar) {
    }

    public final void a(JSONObject obj, String key, Object obj2) throws JSONException {
        kotlin.jvm.internal.o.g(obj, "obj");
        kotlin.jvm.internal.o.g(key, "key");
        try {
            obj.put(key, obj2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WASnapshotConfigProvider", e16, "put with key(" + key + ')', new Object[0]);
        }
    }
}
