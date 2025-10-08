package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes6.dex */
public final class uq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final uq f120518d = new uq();

    public uq() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(7200, "16\u5c81\u4ee5\u4e0a\u672a\u6210\u5e74\u9632\u6c89\u8ff7\u65f6\u957f", null);
        o32.g.d(aVar, iw1.c0.clicfg_finder_old_teens_anti_addict_interval, false, 2, null);
        aVar.a("FINDER_TEENMODE_OLD_TEENS_ANTI_ADDICT_INTERVAL", ph5.c0.i(10, 7200), ph5.c0.i("10s", "2\u5c0f\u65f6"));
        return aVar;
    }
}
