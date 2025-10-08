package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes6.dex */
public final class pt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final pt f120243d = new pt();

    public pt() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, "\u8bc4\u8bba\u533a\u534a\u5c4f\u6709\u7f13\u5b58\u65f6\u91cd\u62c9\u53d6\u6700\u5c0f\u95f4\u9694", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_comment_refresh_min_interval_android, false, 2, null);
        aVar.a("FinderCommentRefreshMinInterval", ph5.c0.i(0, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)), ph5.c0.i("\u4e0d\u8bbe\u9650", "60s"));
        return aVar;
    }
}
