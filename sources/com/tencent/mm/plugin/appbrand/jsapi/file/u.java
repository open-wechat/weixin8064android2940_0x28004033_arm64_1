package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mapsdk.internal.rv;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public interface u {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f76348a = Charset.forName(rv.f32703b);

    String a(ByteBuffer byteBuffer);

    ByteBuffer decode(String str);
}
