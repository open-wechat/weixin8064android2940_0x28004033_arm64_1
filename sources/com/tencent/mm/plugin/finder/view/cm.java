package com.tencent.mm.plugin.finder.view;

import wq4.qs3;

/* loaded from: classes.dex */
public final class cm extends gi {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm(qs3 source) {
        super(source, false, 2, null);
        kotlin.jvm.internal.o.g(source, "source");
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof cm) && ((qs3) this.f124252d).getInteger(1) == ((qs3) ((cm) obj).f124252d).getInteger(1)) ? 0 : 1;
    }

    @Override // c75.c
    public long getItemId() {
        return ((qs3) this.f124252d).getInteger(1);
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
