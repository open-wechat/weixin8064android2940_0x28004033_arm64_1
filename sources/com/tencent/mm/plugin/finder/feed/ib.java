package com.tencent.mm.plugin.finder.feed;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.a81;

/* loaded from: classes2.dex */
public final class ib extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb f101128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f101129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(kb kbVar, HashMap map) {
        super(1);
        this.f101128d = kbVar;
        this.f101129e = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        this.f101128d.f101040m.clear();
        HashMap map = this.f101129e;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                kotlin.jvm.internal.m0.c(map).remove(((a81) it.next()).getString(5));
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (linkedList != null) {
                int iIntValue = ((Number) ((oh5.l) entry.getValue()).f319908e).intValue();
                if (iIntValue > linkedList.size()) {
                    iIntValue = linkedList.size();
                }
                ((a81) ((oh5.l) entry.getValue()).f319907d).getString(0);
                linkedList.add(iIntValue, ((oh5.l) entry.getValue()).f319907d);
            }
        }
        return linkedList;
    }
}
