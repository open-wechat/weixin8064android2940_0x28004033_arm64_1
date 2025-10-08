package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes6.dex */
public final class mg extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final mg f120043d = new mg();

    public mg() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(10000, "\u76f4\u64ad\u548c\u9644\u8fd1\u9884\u62c9\u53d6\u8d85\u65f6\u65f6\u95f4", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_nearby_waiting_preload_timeout_ms, false, 2, null);
        aVar.a("NEARBY_WAITING_PRELOAD_TIMEOUT_MS", ph5.c0.i(5000, 10000, 30000, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)), ph5.c0.i("\u9ed8\u8ba4(10s)", "5s", "10s", "30s", "1min"));
        return aVar;
    }
}
