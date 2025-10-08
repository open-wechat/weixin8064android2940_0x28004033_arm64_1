package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes6.dex */
public final class kq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nq f126915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(nq nqVar) {
        super(0);
        this.f126915d = nqVar;
    }

    @Override // di5.a
    public Object invoke() {
        nq nqVar = this.f126915d;
        WxRecyclerView wxRecyclerView = nqVar.f127212e;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = wxRecyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        nqVar.f127216i = (wq4.j7) nqVar.f127215h.getCustom(4);
        nqVar.D3();
        return oh5.f0.f319900a;
    }
}
