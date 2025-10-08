package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.wcdb.core.Database;

/* loaded from: classes9.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c6 f99633d = new c6();

    public c6() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return ((Database) ((oh5.n) d6.f99657c).getValue()).getTable("FinderRedDotHistoryRecordTable", zc0.a.f443467b);
    }
}
