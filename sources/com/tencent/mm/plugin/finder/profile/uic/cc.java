package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class cc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fc f116661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(fc fcVar) {
        super(0);
        this.f116661d = fcVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = this.f116661d.getRlLayout().getRecyclerView();
        kotlin.jvm.internal.o.d(recyclerView);
        return recyclerView;
    }
}
