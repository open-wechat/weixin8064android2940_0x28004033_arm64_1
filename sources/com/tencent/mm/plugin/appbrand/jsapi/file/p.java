package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public class p implements u {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Charset f76332b;

    public p(Charset charset) {
        this.f76332b = charset;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return new String(zc1.h.a(byteBuffer), this.f76332b);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(str.getBytes(this.f76332b)).order(ByteOrder.LITTLE_ENDIAN);
    }
}
