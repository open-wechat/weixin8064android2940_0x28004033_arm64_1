package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class s60 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s60 f120384d = new s60();

    public s60() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(20, "\u53d1\u8868\u8017\u65f6\u4e0a\u62a5\u540c\u4e2a\u6a21\u5757\u6700\u5927\u6761\u6570", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_post_time_report_module_max_size, false, 2, null);
        aVar.a("FINDER_POST_TIME_REPORT_MODULE_MAX_SIZE", ph5.c0.i(10, 20, 50), ph5.c0.i("10\u6761", "20\u6761", "50\u6761"));
        return aVar;
    }
}
