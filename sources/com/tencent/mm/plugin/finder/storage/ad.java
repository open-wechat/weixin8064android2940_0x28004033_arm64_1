package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class ad extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ad f119350d = new ad();

    public ad() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        boolean z17 = true;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        q32.a aVar = new q32.a(z17, "\u6ed1\u52a8\u4f18\u5316\u51cf\u5c11\u6a2a\u6ed1\u53d8\u7ad6\u6ed1", "FINDER_HORIZONTAL_SWIPE_OPTIMIZATION");
        o32.g.d(aVar, iw1.c0.clicfg_finder_horizontal_swipe_optimization, false, 2, null);
        return aVar;
    }
}
