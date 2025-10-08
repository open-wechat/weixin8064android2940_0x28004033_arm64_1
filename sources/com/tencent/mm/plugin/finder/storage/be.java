package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class be extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final be f119403d = new be();

    public be() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "LoaderStateStore\u7684\u7f13\u5b58\u662f\u5426\u6539\u4e3aLruCache", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_loader_state_store_lru_cache, false, 2, null);
        aVar.a("FINDER_LOADER_STATE_STORE_LRU_CACHE", ph5.c0.i(0, 1), ph5.c0.i("\u5426", "\u662f"));
        return aVar;
    }
}
