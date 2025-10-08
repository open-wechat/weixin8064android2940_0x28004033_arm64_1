package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class w80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final w80 f120597d = new w80();

    public w80() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "\u662f\u5426\u8fc7\u6ee4TAB\u5185\u7684\u670b\u53cb\u7ea2\u70b9", null);
        aVar.a("FINDER_FILTER_FRIEND_REDDOT_IN_FRIEND_TAB", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        o32.g.d(aVar, iw1.d0.clicfg_enable_filter_friend_reddot_in_friend_tab, false, 2, null);
        return aVar;
    }
}
