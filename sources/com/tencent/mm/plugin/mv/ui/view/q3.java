package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes10.dex */
public final class q3 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final t3 f143109d;

    public q3(t3 itemData) {
        kotlin.jvm.internal.o.g(itemData, "itemData");
        this.f143109d = itemData;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f143109d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 3;
    }
}
