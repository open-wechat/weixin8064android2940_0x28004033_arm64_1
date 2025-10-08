package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1389;
    public static final String NAME = "checkDeviceSupportHevc";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCVoid(), h2.class, new g2(this, (com.tencent.mm.plugin.appbrand.service.c0) lVar, i16));
    }
}
