package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class io extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f101143d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io(gp gpVar) {
        super(2);
        this.f101143d = gpVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        tp tpVar = this.f101143d.f100977u;
        if (tpVar != null) {
            RecyclerView recyclerView = tpVar.getRecyclerView();
            recyclerView.getViewTreeObserver().addOnPreDrawListener(new ho(recyclerView, iIntValue, recyclerView));
        }
        return oh5.f0.f319900a;
    }
}
