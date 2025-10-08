package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class ks extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ks f119937d = new ks();

    public ks() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(0.1f, "\u89c6\u9891\u5bbd\u9ad8resize\u5bbd\u9ad8\u6bd4\u9608\u503c");
        o32.g.d(dVar, iw1.c0.clicfg_finder_video_resize_ratio_delta_threshold, false, 2, null);
        dVar.a("FINDER_VIDEO_RESIZE_RATIO_DELTA_THRESHOLD", ph5.c0.i(Float.valueOf(0.0f), Float.valueOf(0.05f), Float.valueOf(0.1f), Float.valueOf(0.2f)), ph5.c0.i("0f", "0.05f", "0.1f", "0.2f"));
        return dVar;
    }
}
