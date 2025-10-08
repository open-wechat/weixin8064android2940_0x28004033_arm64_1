package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.Iterator;
import java.util.LinkedList;
import s65.q1;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f102102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(j0 j0Var) {
        super(0);
        this.f102102d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f102102d.f102147a;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((q1) it.next()).onChanged();
            }
        }
        return oh5.f0.f319900a;
    }
}
