package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.Iterator;
import java.util.LinkedList;
import s65.q1;

/* loaded from: classes2.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f102137d;

    /* renamed from: e */
    public final /* synthetic */ int f102138e;

    /* renamed from: f */
    public final /* synthetic */ int f102139f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var, int i16, int i17) {
        super(0);
        this.f102137d = j0Var;
        this.f102138e = i16;
        this.f102139f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f102137d.f102147a;
        int i16 = this.f102138e;
        int i17 = this.f102139f;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((q1) it.next()).onItemRangeRemoved(i16, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
