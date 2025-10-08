package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class lx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final lx f120003d = new lx();

    public lx() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(5000, "\u7edf\u8ba1\u7f51\u7edc\u60c5\u51b5\u65f6\u95f4\u95f4\u9694MS", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_network_statistic_interval_ms, false, 2, null);
        aVar.a("NETWORK_STATISTIC_INTERVAL_MS", ph5.c0.i(-1, 5000, 10000), ph5.c0.i("\u4e0d\u7edf\u8ba1", "5s", "10s"));
        return aVar;
    }
}
