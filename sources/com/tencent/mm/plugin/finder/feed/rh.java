package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class rh implements c75.y0 {
    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        LinkedList<c75.x0> linkedList = data.f20470i;
        for (c75.x0 x0Var : linkedList) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", " last firstVisibleItemPosition " + data.f20465d + "  lastVisibleItemPosition :" + data.f20466e + "    lastFirstVisibleItemPosition   " + data.f20463b + " lastLastVisibleItemPosition  " + data.f20464c + "  diffVisibleDataList.size:" + linkedList.size() + " acrossDataList " + data.f20468g.size() + "   visibleDataList:" + data.f20467f.size(), null);
    }
}
