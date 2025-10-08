package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b2 f119379d = new b2();

    public b2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(30, "18054\u9650\u5236\u66dd\u5149\u6570\u4e0a\u62a5", null);
        o32.g.d(aVar, iw1.d0.clicfg_finder_18054_exposed_count_limit, false, 2, null);
        aVar.a("DEBUG_POST_UPLOAD_BLOCK", new ArrayList(ph5.c0.i(30, 3)), ph5.c0.i("\u9ed8\u8ba430", "3"));
        return aVar;
    }
}
