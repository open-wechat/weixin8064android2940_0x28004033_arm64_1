package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u1 f120478d = new u1();

    public u1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u662f\u5426\u652f\u6301\u89e3\u7801\u5668\u590d\u7528", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_ftpp_codec_reuse, false, 2, null);
        aVar.a("ENABLE_MEDIA_CODEC_REUSE", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return aVar;
    }
}
