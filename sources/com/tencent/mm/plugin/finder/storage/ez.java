package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class ez extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final ez f119609d = new ez();

    public ez() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "\u652f\u6301\u533f\u540d\u8d5e", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_self_private_like_enable, false, 2, null);
        aVar.a("USERINFO_SELF_PRIVATE_LIKE_INT_SYNC", new ArrayList(ph5.c0.i(0, 1, 0)), ph5.c0.i("\u9ed8\u8ba4", "\u652f\u6301", "\u4e0d\u652f\u6301"));
        return aVar;
    }
}
