package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class vz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final vz f120579d = new vz();

    public vz() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(300, "loadmore\u5047\u83ca\u82b1\u65f6\u957f", null);
        aVar.b("FinderFakeLoadingDurationMS");
        aVar.a("TIMELINE_LOADING_EXPIRED_TIME", ph5.c0.i(100, 200, 400, 500, 600, 700, 800, 1000, 3000), ph5.c0.i("100", "200", "400", "500", "600", "700", "800", "1000", "3000"));
        return aVar;
    }
}
