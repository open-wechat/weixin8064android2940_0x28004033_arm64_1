package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes7.dex */
public final class m1 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final p1 f143080d;

    public m1(p1 commentItemData) {
        kotlin.jvm.internal.o.g(commentItemData, "commentItemData");
        this.f143080d = commentItemData;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f143080d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 2;
    }
}
