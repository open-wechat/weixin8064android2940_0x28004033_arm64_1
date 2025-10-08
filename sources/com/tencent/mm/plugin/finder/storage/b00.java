package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b00 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b00 f119376d = new b00();

    public b00() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(172800000, "2\u5929\u4e0d\u51fa\u9608\u503c", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_2_day_threshold, false, 2, null);
        aVar.a("TWO_DAY_THRESHOLD", new ArrayList(ph5.c0.i(172800000, 20000, 120000)), ph5.c0.i("2\u5929", "20 \u79d2", "2 \u5206\u949f"));
        o32.g.d(aVar, iw1.d0.clicfg_finder_like_comment_edu, false, 2, null);
        aVar.a("DEBUG_SELF_LIKE_EDU", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u652f\u6301"));
        return aVar;
    }
}
