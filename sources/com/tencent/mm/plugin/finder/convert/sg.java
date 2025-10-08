package com.tencent.mm.plugin.finder.convert;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class sg extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f98835e;

    public sg(int i16) {
        this.f98835e = i16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44906ai2;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.k1 item = (sf2.k1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListItemConvert", "[updateLiveList]onBindViewHolder holder:" + holder + " tabType:" + this.f98835e + ",position:" + i16 + ",type:" + i17 + ',' + item, null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
