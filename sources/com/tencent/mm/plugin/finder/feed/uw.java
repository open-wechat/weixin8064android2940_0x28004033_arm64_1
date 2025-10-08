package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class uw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ or f105002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f105003e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw(or orVar, yx yxVar) {
        super(1);
        this.f105002d = orVar;
        this.f105003e = yxVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        sf2.j5 j5Var;
        int iIntValue = ((Number) obj).intValue();
        androidx.recyclerview.widget.c2 adapter = ((gz) this.f105002d).getRecyclerView().getAdapter();
        int iX = adapter != null ? iIntValue - ((c75.n0) adapter).X() : -1;
        yx yxVar = this.f105003e;
        int size = yxVar.C.getDataListJustForAdapter().size();
        if (size > 0) {
            if ((iX >= 0 && iX < size) && (j5Var = (sf2.j5) yxVar.C.safeGet(iX)) != null && (j5Var instanceof BaseFinderFeed)) {
                return (BaseFinderFeed) j5Var;
            }
        }
        return null;
    }
}
