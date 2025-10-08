package com.tencent.mm.feature.finder.live;

import com.tencent.wcdb.core.Database;

/* loaded from: classes3.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h4 f62892d = new h4();

    public h4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        rg0.j1.b().c();
        Database database = (Database) ((oh5.n) rf2.g.f344927a).getValue();
        kotlin.jvm.internal.o.f(database, "<get-db>(...)");
        return new rf2.e(database);
    }
}
