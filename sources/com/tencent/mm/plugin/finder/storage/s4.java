package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s4 f120378d = new s4();

    public s4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u6a2a\u5c4f\u64ad\u653e\u5668\u9884\u52a0\u8f7d\u7f13\u5b58\u6709\u6548\u671fs", null);
        aVar.a("FINDER_BIZ_PRELOAD_CACHE_VALID_INTERVAL", ph5.c0.i(0, 10, 30), ph5.c0.i("\u7528\u540e\u53f0", "10s", "30s"));
        return aVar;
    }
}
