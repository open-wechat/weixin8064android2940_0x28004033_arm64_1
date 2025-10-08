package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public class m implements u {

    /* renamed from: b, reason: collision with root package name */
    public final Charset f76319b = Charset.forName("US-ASCII");

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        return new String(zc1.h.a(byteBuffer), this.f76319b);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(str.getBytes(this.f76319b));
    }
}
