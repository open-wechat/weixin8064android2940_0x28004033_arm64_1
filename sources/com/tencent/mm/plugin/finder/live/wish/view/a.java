package com.tencent.mm.plugin.finder.live.wish.view;

import wq4.vj3;

/* loaded from: classes.dex */
public final class a implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final vj3 f113842d;

    public a(vj3 info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f113842d = info;
    }

    @Override // c75.c
    public long getItemId() {
        String string;
        vj3 vj3Var = this.f113842d;
        if (vj3Var == null || (string = vj3Var.getString(0)) == null) {
            return 0L;
        }
        return string.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
