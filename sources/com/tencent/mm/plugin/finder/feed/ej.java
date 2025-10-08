package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ej extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f100801d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(zk zkVar) {
        super(0);
        this.f100801d = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        zk zkVar = this.f100801d;
        int i16 = zkVar.f105449u + 1;
        WxRecyclerAdapter wxRecyclerAdapter = zkVar.g().f100712e;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        int iX = i16 + wxRecyclerAdapter.X();
        wk wkVar = new wk(400, zkVar.f105435d);
        wkVar.f7684a = iX;
        RecyclerView.LayoutManager layoutManager = zkVar.g().f100711d.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.startSmoothScroll(wkVar);
        }
        return oh5.f0.f319900a;
    }
}
