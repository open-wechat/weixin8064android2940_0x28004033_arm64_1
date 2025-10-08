package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i4 f119800d = new i4();

    public i4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u89c6\u9891\u5168\u5c40\u7eed\u64ad\u56de\u6eda\u65f6\u95f4s", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_auto_seek_rollback_time, false, 2, null);
        aVar.a("FINDER_AUTO_SEEK_ROLLBACK_TIME", ph5.c0.i(0, 3, 5), ph5.c0.i("0s", "3s", "5s"));
        return aVar;
    }
}
