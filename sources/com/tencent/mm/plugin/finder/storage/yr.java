package com.tencent.mm.plugin.finder.storage;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes6.dex */
public final class yr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final yr f120719d = new yr();

    public yr() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(30000, "\u9000\u540e\u53f0\u56de\u6536\u6240\u6709\u64ad\u653e\u5668\u65f6\u95f4\u95f4\u9694", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_trim_all_video_view_background_interval_ms, false, 2, null);
        aVar.a("FINDER_TRIM_ALL_VIDEO_VIEW_BACKGROUND_INTERVAL_MS", ph5.c0.i(-1, 0, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL), 180000), ph5.c0.i("\u4e0d\u56de\u6536", "\u7acb\u5373\u56de\u6536", "\u9000\u540e\u53f01\u5206\u949f", "\u9000\u540e\u53f03\u5206\u949f"));
        return aVar;
    }
}
