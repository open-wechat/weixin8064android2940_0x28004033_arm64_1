package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public class s implements u {

    /* renamed from: b, reason: collision with root package name */
    public final Charset f76339b = Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public String a(ByteBuffer byteBuffer) {
        return new String(zc1.h.a(byteBuffer), this.f76339b);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.file.u
    public ByteBuffer decode(String str) {
        return ByteBuffer.wrap(str.getBytes(this.f76339b));
    }
}
