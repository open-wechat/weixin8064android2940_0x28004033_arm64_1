package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o5 f120130d = new o5();

    public o5() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1800, "\u6e05\u7406\u89c6\u9891\u53f7\u591a\u4efb\u52a1activity\u9608\u503cs", null);
        aVar.a("FINDER_CLEAN_MULTI_TASK_THRESHOLD", ph5.c0.i(0, 10, 1800), ph5.c0.i("\u5173", "10s", "30min"));
        o32.g.d(aVar, iw1.d0.clicfg_finder_clean_multi_task_threshold, false, 2, null);
        return aVar;
    }
}
