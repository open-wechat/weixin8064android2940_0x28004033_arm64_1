package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class n0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1532;
    private static final String NAME = "openBizPublishImage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject data, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        data.put("sourceAppId", env.getAppId());
        JSONObject jSONObjectA = zc1.v.a(data.optJSONObject("externalFileRefs"), env.getFileSystem());
        if (jSONObjectA != null) {
            data.remove("externalFileRefs");
            data.put("externalFileRefs", jSONObjectA);
        }
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(data.toString()), l0.class, new m0(env, i16, this));
    }
}
