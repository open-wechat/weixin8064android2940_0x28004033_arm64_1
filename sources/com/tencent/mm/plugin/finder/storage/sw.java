package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class sw extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final sw f120417d = new sw();

    public sw() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(1, "MARK_READ_OPEN", null);
        aVar.b("FinderMarkReadOpenControl");
        aVar.a("FinderMarkReadOpenControl", new ArrayList(ph5.c0.i(0, 1, 0)), ph5.c0.i("\u9ed8\u8ba4(1)", "\u6253\u5f00\u5165\u53e3(1)", "\u5173\u95ed\u5165\u53e3(0)"));
        return aVar;
    }
}
