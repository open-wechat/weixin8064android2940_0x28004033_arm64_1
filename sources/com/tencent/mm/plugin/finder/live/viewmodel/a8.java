package com.tencent.mm.plugin.finder.live.viewmodel;

import wq4.zx2;

/* loaded from: classes3.dex */
public final class a8 implements sf2.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final zx2 f110493d;

    public a8(zx2 switchInfo) {
        kotlin.jvm.internal.o.g(switchInfo, "switchInfo");
        this.f110493d = switchInfo;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f110493d.getString(0) != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return a8.class.hashCode();
    }
}
