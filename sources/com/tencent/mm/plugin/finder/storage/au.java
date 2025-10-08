package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class au extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final au f119367d = new au();

    public au() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(600000, "getUserAgent\u8c03\u7528\u65f6\u95f4\u95f4\u9694", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_get_user_agent_call_interval, false, 2, null);
        aVar.a("FinderGetUserAgentIntervalMs", ph5.c0.i(600000, 30000, 0), ph5.c0.i("10\u5206\u949f", "30\u79d2", "\u4e0d\u9650\u5236"));
        return aVar;
    }
}
