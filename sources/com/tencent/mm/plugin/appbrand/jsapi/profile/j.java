package com.tencent.mm.plugin.appbrand.jsapi.profile;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j extends h {
    private static final int CTRL_INDEX = 1229;
    private static final String NAME = "openWeComUserProfileForFakeNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.profile.h
    public AppBrandProxyUIProcessTask$ProcessRequest C(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject data, int i16) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String string = data.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return new ReqJumpToProfileRequest(string);
    }
}
