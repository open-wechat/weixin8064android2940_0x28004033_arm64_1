package com.tencent.mm.plugin.appbrand.jsapi;

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g6 extends f {
    public static final int CTRL_INDEX = 916;
    public static final String NAME = "getRandomValues";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            return;
        }
        int iOptInt = jSONObject != null ? jSONObject.optInt("length", -1) : -1;
        if (iOptInt <= 0) {
            lVar.a(i16, o("fail: illegal length"));
            return;
        }
        byte[] bArr = new byte[iOptInt];
        new SecureRandom().nextBytes(bArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ByteBuffer byteBufferE = com.tencent.mm.plugin.appbrand.utils.u3.e(bArr);
        kotlin.jvm.internal.o.f(byteBufferE, "wrapDirectByteBuffer(...)");
        linkedHashMap.put("randomValues", byteBufferE);
        if (com.tencent.mm.plugin.appbrand.utils.t3.FAIL_SIZE_EXCEED_LIMIT != com.tencent.mm.plugin.appbrand.utils.u3.d(lVar.getJsRuntime(), linkedHashMap, (com.tencent.mm.plugin.appbrand.utils.s3) lVar.b(com.tencent.mm.plugin.appbrand.utils.s3.class))) {
            lVar.a(i16, r("ok", linkedHashMap));
        } else {
            lVar.a(i16, o("fail: internal error"));
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiGetRandomValues", "invoke, convert NativeBuffer fail", null);
        }
    }
}
