package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import vn.w0;

/* loaded from: classes8.dex */
public final class w {
    public w(kotlin.jvm.internal.i iVar) {
    }

    public final String a() {
        String strF = vj0.b.f();
        if (w0.q()) {
            return strF + "arm64-v8a/wz_720_7712_k5_crf.bin";
        }
        return strF + "armeabi-v7a/wz_720_7712_k5_crf.bin";
    }

    public final String b() {
        String strF = vj0.b.f();
        if (w0.q()) {
            return strF + "arm64-v8a/libtpmonet.so";
        }
        return strF + "armeabi-v7a/libtpmonet.so";
    }
}
