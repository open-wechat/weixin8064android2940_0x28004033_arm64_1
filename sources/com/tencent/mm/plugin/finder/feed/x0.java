package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes2.dex */
public final class x0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f105176d;

    public x0(j1 j1Var) {
        this.f105176d = j1Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f105176d.D(adapter, view, i16);
    }
}
