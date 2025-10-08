package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class zs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final zs f120772d = new zs();

    public zs() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u662f\u5426\u4f7f\u7528Lru\u4f18\u5316FinderWxProfileManager\u7f13\u5b58", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_wx_profile_manager_lru_cache, false, 2, null);
        aVar.a("FINDER_WX_PROFILE_MANAGER_OPT", ph5.c0.i(0, 1), ph5.c0.i("\u5426", "\u662f"));
        return aVar;
    }
}
