package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class im extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final im f119831d = new im();

    public im() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(0.25f, "\u89c6\u9891\u53f7\u6ed1\u52a8\u5e27\u7387\u91c7\u6837\u63a7\u5236");
        o32.g.d(dVar, iw1.d0.clicfg_finder_scroll_fps_enable, false, 2, null);
        dVar.a("FinderScrollFps", ph5.c0.i(Float.valueOf(0.0f), Float.valueOf(1.0f)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return dVar;
    }
}
