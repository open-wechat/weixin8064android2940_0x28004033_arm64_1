package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class sz extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final sz f120420d = new sz();

    public sz() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(0, "3\u59292\u5929\u603b\u5f00\u5173", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_3_day_2_day_enable, false, 2, null);
        aVar.a("THREE_DAY_TWO_DAY_ENABLE", new ArrayList(ph5.c0.i(0, 1)), ph5.c0.i("\u5173\u95ed", "\u6253\u5f00"));
        return aVar;
    }
}
