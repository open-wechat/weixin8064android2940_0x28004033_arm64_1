package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class r implements u {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        return new String(zc1.h.a(byteBuffer), u.f76348a);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(str.getBytes(u.f76348a));
    }
}
