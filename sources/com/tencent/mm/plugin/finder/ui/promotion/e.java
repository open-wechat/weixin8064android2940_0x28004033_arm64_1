package com.tencent.mm.plugin.finder.ui.promotion;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;
import wq4.t51;

/* loaded from: classes2.dex */
public final class e implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final t51 f121934d;

    public e(t51 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f121934d = info;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return e.class.getName().hashCode();
    }
}
