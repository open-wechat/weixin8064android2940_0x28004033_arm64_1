package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes6.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j3 f119851d = new j3();

    public j3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, "\u89c6\u9891\u53f7app push \u5ef6\u8fdf\u65f6\u95f4", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_app_push_delay_show_ms, false, 2, null);
        aVar.a("FINDER_APP_PUSH_DELAY_SETTING", ph5.c0.i(5000, 10000, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)), ph5.c0.i("5s", "10s", "60s"));
        return aVar;
    }
}
