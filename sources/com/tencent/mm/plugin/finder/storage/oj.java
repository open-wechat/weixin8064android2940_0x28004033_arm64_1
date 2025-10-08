package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class oj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final oj f120182d = new oj();

    public oj() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u9700\u8981\u591a\u5c11\u6570\u636e\u8d77\u64ad", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_preload_packet_duration_ms, false, 2, null);
        aVar.a("FINDER_PRELOAD_PACKET_DURATION_MS", ph5.c0.i(0, 3000, 5000, 10000), ph5.c0.i("0s", "3s", "5s", "10s"));
        return aVar;
    }
}
