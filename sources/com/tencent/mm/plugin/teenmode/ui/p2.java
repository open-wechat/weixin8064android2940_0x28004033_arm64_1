package com.tencent.mm.plugin.teenmode.ui;

import wq4.sq2;

/* loaded from: classes.dex */
public final class p2 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final sq2 f163195d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f163196e;

    public p2(w2 w2Var, sq2 visibleTagInfo) {
        kotlin.jvm.internal.o.g(visibleTagInfo, "visibleTagInfo");
        this.f163195d = visibleTagInfo;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f163195d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
