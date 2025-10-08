package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.Iterator;
import java.util.LinkedList;
import s65.q1;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f102118d;

    /* renamed from: e */
    public final /* synthetic */ int f102119e;

    /* renamed from: f */
    public final /* synthetic */ int f102120f;

    /* renamed from: g */
    public final /* synthetic */ Object f102121g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(j0 j0Var, int i16, int i17, Object obj) {
        super(0);
        this.f102118d = j0Var;
        this.f102119e = i16;
        this.f102120f = i17;
        this.f102121g = obj;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f102118d.f102147a;
        int i16 = this.f102119e;
        int i17 = this.f102120f;
        Object obj = this.f102121g;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((q1) it.next()).onItemRangeChanged(i16, i17, obj);
            }
        }
        return oh5.f0.f319900a;
    }
}
