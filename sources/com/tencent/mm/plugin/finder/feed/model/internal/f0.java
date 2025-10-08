package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.Iterator;
import java.util.LinkedList;
import s65.q1;

/* loaded from: classes2.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f102128d;

    /* renamed from: e */
    public final /* synthetic */ int f102129e;

    /* renamed from: f */
    public final /* synthetic */ int f102130f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j0 j0Var, int i16, int i17) {
        super(0);
        this.f102128d = j0Var;
        this.f102129e = i16;
        this.f102130f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f102128d.f102147a;
        int i16 = this.f102129e;
        int i17 = this.f102130f;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((q1) it.next()).onItemRangeInserted(i16, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
