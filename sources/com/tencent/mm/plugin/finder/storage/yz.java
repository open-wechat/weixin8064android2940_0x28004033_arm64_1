package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class yz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final yz f120727d = new yz();

    public yz() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u5168\u5c40 TL snap \u6ed1\u52a8\u4f53\u9a8c", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_enable_global_snap, false, 2, null);
        aVar.a("TIMELINE_SNAP_GLOBAL", ph5.c0.i(1, 0), ph5.c0.i("\u6253\u5f00", "\u5173\u95ed"));
        return aVar;
    }
}
