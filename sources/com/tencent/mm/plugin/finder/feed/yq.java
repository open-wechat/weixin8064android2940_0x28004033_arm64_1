package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class yq implements c75.y0 {

    /* renamed from: a */
    public final /* synthetic */ br f105304a;

    public yq(br brVar) {
        this.f105304a = brVar;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        br brVar = this.f105304a;
        LinkedList linkedList = brVar.f100550q;
        LinkedList linkedList2 = data.f20470i;
        if (linkedList == null) {
            brVar.f100550q = linkedList2;
        } else {
            brVar.a(linkedList2);
        }
    }
}
