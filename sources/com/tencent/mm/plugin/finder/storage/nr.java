package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes6.dex */
public final class nr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final nr f120111d = new nr();

    public nr() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(300000, "3tab\u6d41\u81ea\u52a8\u5237\u65b0\u7f13\u5b58\u65f6\u95f4", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_timeline_refresh_expired, false, 2, null);
        aVar.a("AUTO_REEFRESH_CACHE_INTERVAL", ph5.c0.i(300000, 10000, 30000, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)), ph5.c0.i("\u9ed8\u8ba4(5min)", "10s", "30s", "1min"));
        aVar.f316321p = "\u5e38\u7528";
        return aVar;
    }
}
