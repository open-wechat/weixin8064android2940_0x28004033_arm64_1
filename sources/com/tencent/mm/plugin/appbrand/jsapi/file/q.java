package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public class q implements u {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Charset f76333b;

    public q(Charset charset) {
        this.f76333b = charset;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return new String(zc1.h.a(byteBuffer), this.f76333b);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(str.getBytes(this.f76333b)).order(ByteOrder.LITTLE_ENDIAN);
    }
}
