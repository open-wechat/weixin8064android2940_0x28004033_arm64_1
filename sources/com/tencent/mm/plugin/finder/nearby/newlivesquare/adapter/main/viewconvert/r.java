package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.h91;
import wq4.i91;

/* loaded from: classes2.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r f114964d = new r();

    public r() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList product_item = ((i91) obj).f401417f;
        kotlin.jvm.internal.o.f(product_item, "product_item");
        ArrayList arrayList = new ArrayList(ph5.d0.q(product_item, 10));
        Iterator it = product_item.iterator();
        while (it.hasNext()) {
            arrayList.add(ah0.v.t(((h91) it.next()).f400627i));
        }
        return ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
    }
}
