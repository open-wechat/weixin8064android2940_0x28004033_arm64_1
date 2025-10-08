package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class dy extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final dy f119557d = new dy();

    public dy() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        s32.a aVar = new s32.a(1200000L, "\u9884\u52a0\u8f7ddebug\u8f6e\u8be2\u65f6\u957f");
        o32.g.d(aVar, iw1.d0.clicfg_finder_check_preload_tab_refresh_time, false, 2, null);
        aVar.a("PRELOAD_DURATION", new ArrayList(ph5.c0.i(1200000L, 5000L, 10000L, 60000L)), ph5.c0.i("\u9ed8\u8ba4(20min)", "5s", "10s", "1min"));
        return aVar;
    }
}
