package com.tencent.mm.plugin.appbrand.jsapi.channels;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x extends o {
    private static final int CTRL_INDEX = 1339;
    public static final String NAME = "openChannelsRedPacketPublish";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o, com.tencent.mm.plugin.appbrand.jsapi.channels.m
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, JSONObject jSONObject2, int i16) throws JSONException {
        this.f76531e = false;
        super.C(lVar, jSONObject, jSONObject2, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.channels.o
    public String E() {
        return NAME;
    }
}
