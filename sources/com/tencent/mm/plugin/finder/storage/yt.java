package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class yt extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final yt f120721d = new yt();

    public yt() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        p32.d dVar = new p32.d(0.0f, "\u5173\u6ce8\u53cc\u6d41\u66dd\u5149\u4e0a\u62a5\u6700\u4f4e\u6bd4\u4f8b");
        o32.g.d(dVar, iw1.d0.clicfg_finder_follow_mark_read_percent, false, 2, null);
        dVar.a("FinderFollowFlowMarkReadPercent", ph5.c0.i(Float.valueOf(0.5f), Float.valueOf(0.3f), Float.valueOf(0.0f)), ph5.c0.i("50%", "30%", "0%"));
        return dVar;
    }
}
