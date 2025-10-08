package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class t60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final t60 f120439d = new t60();

    public t60() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(100, "\u53d1\u8868\u8017\u65f6\u4e0a\u62a5\u6574\u4f53\u6700\u5927\u6761\u6570", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_post_time_report_total_max_size, false, 2, null);
        aVar.a("FINDER_POST_TIME_REPORT_TOTAL_MAX_SIZE", ph5.c0.i(20, 100, 300), ph5.c0.i("20\u6761", "100\u6761", "300\u6761"));
        return aVar;
    }
}
