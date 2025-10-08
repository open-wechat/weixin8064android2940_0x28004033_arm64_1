package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class dt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final dt f119552d = new dt();

    public dt() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u4fee\u590dreinit selector", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_fix_reinit_selector_enable, false, 2, null);
        aVar.a("FIX_REINIT_SELECTOR_ENABLE", ph5.c0.i(1, 0), ph5.c0.i("\u6253\u5f00", "\u5173\u95ed"));
        return aVar;
    }
}
