package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class c0 {

    /* renamed from: a */
    public final List f97479a;

    public c0(j0 j0Var, c75.s0 holder, BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.tencent.mm.plugin.finder.ui.e2(holder, item));
        arrayList.add(new com.tencent.mm.plugin.finder.ui.c2(holder, item, j0Var.f98050g));
        arrayList.add(new com.tencent.mm.plugin.finder.ui.a2(holder, item));
        arrayList.add(new b0(holder, item, j0Var.f98049f, null, 8, null));
        if (!item.getFeedObject().isLive()) {
            arrayList.add(new com.tencent.mm.plugin.finder.ui.z1(holder, item, j0Var.f98049f, j0Var.f98050g));
        }
        this.f97479a = arrayList;
    }
}
