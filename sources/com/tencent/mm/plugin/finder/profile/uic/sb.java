package com.tencent.mm.plugin.finder.profile.uic;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class sb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ vb f117320d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(vb vbVar) {
        super(0);
        this.f117320d = vbVar;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = this.f117320d.getRlLayout().getRecyclerView();
        kotlin.jvm.internal.o.d(recyclerView);
        return recyclerView;
    }
}
