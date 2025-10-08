package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.math.BigInteger;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class o implements u {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        return new BigInteger(1, zc1.h.a(byteBuffer)).toString(16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(new BigInteger(str, 16).toByteArray());
    }
}
