package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class ds extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ds f119551d = new ds();

    public ds() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u89c6\u9891\u53f7UI\u5237\u65b0\u5e27\u7387", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_ui_render_fps, false, 2, null);
        aVar.a("FINDER_RENDER_VIEW_TYPE", ph5.c0.i(0, 65, 95, 125), ph5.c0.i("\u9ed8\u8ba4", "60fps", "90fps", "120fps"));
        return aVar;
    }
}
