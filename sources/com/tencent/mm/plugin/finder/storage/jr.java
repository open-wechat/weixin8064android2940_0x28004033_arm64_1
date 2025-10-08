package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class jr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final jr f119884d = new jr();

    public jr() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(3600, "\u540c\u57cetab\u9884\u52a0\u8f7d\u7f13\u5b58\u8fc7\u671f\u65f6\u95f4", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_timeline_lbs_samecity_tab_preload_cache_expried_time_sec, false, 2, null);
        aVar.a("FINDER_TIMELINE_LBS_SAMECITY_PRELOAD_CACHE_EXPRIED_TIME", ph5.c0.i(60, 3600), ph5.c0.i("60\u79d2", "3600\u79d2"));
        return aVar;
    }
}
