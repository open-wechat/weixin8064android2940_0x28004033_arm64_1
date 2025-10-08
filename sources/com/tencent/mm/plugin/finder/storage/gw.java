package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class gw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final gw f119737d = new gw();

    public gw() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u662f\u5426\u652f\u6301\u5206\u4eab\u4e13\u8f91\u9884\u52a0\u8f7d", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_share_album_preload_enable, false, 2, null);
        aVar.a("IS_ENABLE_SHARE_ALBUM_PRELOAD", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return aVar;
    }
}
