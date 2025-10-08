package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m2 f120011d = new m2();

    public m2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(3, "\u5e38\u8bfb\u8d26\u53f7\u4e00\u5929\u6700\u591a\u51fa a \u6b21", null);
        aVar.a("FINDER_ACCOUNT_INFO_UPDATE_ONE_DAY_MAX_COUNT", ph5.c0.i(0, -1, 3, 5, 100), ph5.c0.i("\u7981\u6b62\u51fa", "\u65e0\u9650\u5236", "3", "5", "200"));
        o32.g.d(aVar, iw1.c0.clicfg_finder_one_day_max_count, false, 2, null);
        return aVar;
    }
}
