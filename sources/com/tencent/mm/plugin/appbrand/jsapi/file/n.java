package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.util.Base64;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class n implements u {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        return new String(Base64.encode(zc1.h.a(byteBuffer), 2), u.f76348a);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(Base64.decode(str.getBytes(u.f76348a), 2));
    }
}
