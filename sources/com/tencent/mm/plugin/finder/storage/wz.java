package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class wz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final wz f120626d = new wz();

    public wz() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        s32.a aVar = new s32.a(0L, "refresh\u5047\u83ca\u82b1\u65f6\u957f");
        o32.g.d(aVar, iw1.d0.clicfg_finder_fake_preload_tab_refresh_time, false, 2, null);
        aVar.a("TIMELINE_REFRESH_EXPIRED_TIME", new ArrayList(ph5.c0.i(500L, 100L, 200L, 400L, 500L, 600L, 700L, 800L, 1000L, 3000L)), ph5.c0.i("\u9ed8\u8ba4(500)", "100", "200", "400", "500", "600", "700", "800", "1000", "3000"));
        return aVar;
    }
}
