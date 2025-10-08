package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class bt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final bt f119418d = new bt();

    public bt() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(10000, "\u53d1\u73b0\u9875\u9884\u6e32\u67d3Buffer\u5927\u5c0f", null);
        o32.g.d(aVar, iw1.d0.clicfg_find_page_pre_render_min_buffer, false, 2, null);
        aVar.a("FIND_PAGE_PRE_RENDER_MIN_BUF", ph5.c0.i(3000, 5000, 15000), ph5.c0.i("3s", "5s", "15s"));
        return aVar;
    }
}
