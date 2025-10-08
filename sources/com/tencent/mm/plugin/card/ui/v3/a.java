package com.tencent.mm.plugin.card.ui.v3;

import wq4.gr;

/* loaded from: classes4.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public gr f89903d;

    public final gr a() {
        gr grVar = this.f89903d;
        if (grVar != null) {
            return grVar;
        }
        kotlin.jvm.internal.o.o("recentlyUsedCell");
        throw null;
    }

    @Override // c75.c
    public long getItemId() {
        return a().f400193d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
