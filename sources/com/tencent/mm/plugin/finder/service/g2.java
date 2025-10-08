package com.tencent.mm.plugin.finder.service;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.yq0;

/* loaded from: classes.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f118614d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f118615e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(int i16, LinkedList linkedList) {
        super(1);
        this.f118614d = i16;
        this.f118615e = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f it = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("recordPreloadFeed error commentScene:");
        sb6.append(this.f118614d);
        sb6.append(' ');
        LinkedList<yq0> linkedList = this.f118615e;
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (yq0 yq0Var : linkedList) {
            arrayList.add("objectId:" + yq0Var.getLong(0) + " exportId:" + yq0Var.getString(1));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.e("FinderFeedDetailService", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
