package com.tencent.mm.plugin.address.ui;

import com.tencent.mm.plugin.address.model.RcptItem;

/* loaded from: classes10.dex */
public final class v0 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public RcptItem f70261d;

    public v0(RcptItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f70261d = item;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        RcptItem rcptItem = this.f70261d;
        RcptItem rcptItem2 = m1.G;
        return kotlin.jvm.internal.o.b(rcptItem, m1.H) ? 2 : 1;
    }

    public String toString() {
        return super.toString();
    }
}
