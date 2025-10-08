package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g4 f119699d = new g4();

    public g4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(10, "\u89c6\u9891\u5168\u5c40\u7eed\u64ad\u8ddd\u79bb\u5f53\u524d\u64ad\u653e\u65f6\u95f4\u9608\u503cs", null);
        aVar.a("FINDER_AUTO_SEEK_INTERVAL_THRESHOLD", ph5.c0.i(0, 10), ph5.c0.i("0s", "10s"));
        o32.g.d(aVar, iw1.d0.clicfg_finder_auto_seek_interval_threshold, false, 2, null);
        return aVar;
    }
}
