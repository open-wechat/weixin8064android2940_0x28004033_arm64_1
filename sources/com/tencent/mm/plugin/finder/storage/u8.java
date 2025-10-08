package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u8 f120494d = new u8();

    public u8() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u89c6\u9891\u53f7\u6295\u5c4f\u529f\u80fd\u5f00\u5173", null);
        aVar.a("FINDER_DLNA_PROJECTION_SCREEN_SWITCH", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173", "\u5f00"));
        o32.g.d(aVar, iw1.d0.clicfg_finder_projection_screen, false, 2, null);
        return aVar;
    }
}
