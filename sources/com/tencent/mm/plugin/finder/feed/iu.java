package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class iu implements s65.q1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju f101146d;

    public iu(ju juVar) {
        this.f101146d = juVar;
    }

    public final WxRecyclerAdapter a() {
        return ((ou) this.f101146d.c()).e();
    }

    @Override // s65.m1
    public void onChanged() {
        ju juVar = this.f101146d;
        int size = juVar.f101280q.getSize();
        juVar.f101280q.getDataListJustForAdapter().clear();
        onItemRangeRemoved(0, size);
        juVar.f101280q.getDataListJustForAdapter().addAll(juVar.f101271e.getDataListJustForAdapter());
        onItemRangeInserted(0, juVar.f101271e.getSize());
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17) {
        ((ou) this.f101146d.c()).f().onItemRangeChanged(i16 + a().X(), i17);
    }

    @Override // s65.m1
    public void onItemRangeInserted(int i16, int i17) {
        ((ou) this.f101146d.c()).f().onItemRangeInserted(i16 + a().X(), i17);
    }

    @Override // s65.m1
    public void onItemRangeMoved(int i16, int i17, int i18) {
        ((ou) this.f101146d.c()).f().onItemRangeMoved(i16 + a().X(), i17 + a().X(), i18);
    }

    @Override // s65.m1
    public void onItemRangeRemoved(int i16, int i17) {
        ((ou) this.f101146d.c()).f().onItemRangeRemoved(i16 + a().X(), i17);
    }

    @Override // s65.p1
    public void onPreFinishLoadMore(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ((ou) this.f101146d.c()).f().O(reason);
    }

    @Override // s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ((ou) this.f101146d.c()).f().onPreFinishLoadMoreSmooth(reason);
    }

    @Override // s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        ((ou) this.f101146d.c()).f().onPreFinishRefresh(reason);
    }

    @Override // s65.m1
    public void onItemRangeChanged(int i16, int i17, Object obj) {
        ((ou) this.f101146d.c()).f().onItemRangeChanged(i16 + a().X(), i17, obj);
    }
}
