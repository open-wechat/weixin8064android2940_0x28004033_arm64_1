package com.tencent.mm.plugin.finder.live.widget;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.df1;

/* loaded from: classes.dex */
public final class t40 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f113189d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t40(LinkedList linkedList) {
        super(1);
        this.f113189d = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        df1 resultItem = (df1) obj;
        kotlin.jvm.internal.o.g(resultItem, "resultItem");
        Iterator it = this.f113189d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((df1) next).getString(0), resultItem.getString(0))) {
                break;
            }
        }
        return Boolean.valueOf(next != null);
    }
}
