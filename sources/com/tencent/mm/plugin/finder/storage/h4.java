package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h4 f119749d = new h4();

    public h4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(86400, "\u89c6\u9891\u672c\u5730\u7eed\u64ad\u8ddd\u79bb\u4e0a\u6b21\u64ad\u653e\u95f4\u9694s", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_auto_seek_local_interval, false, 2, null);
        aVar.a("FINDER_AUTO_SEEK_LOCAL_INTERVAL", ph5.c0.i(0, 86400, 60, 10), ph5.c0.i("\u4e0d\u5224\u65ad", "24\u5c0f\u65f6", "1\u5206\u949f", "10s"));
        return aVar;
    }
}
