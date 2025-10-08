package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class ya extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ya f120700d = new ya();

    public ya() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u662f\u5426\u4fee\u590dFinderCache\u9650\u5236\u4e2a\u6570\u95ee\u9898", null);
        o32.g.d(aVar, iw1.c0.clicfg_fix_finder_cache_trim_size_bug, false, 2, null);
        aVar.a("FixFinderCacheTrimSize", ph5.c0.i(0, 1), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return aVar;
    }
}
