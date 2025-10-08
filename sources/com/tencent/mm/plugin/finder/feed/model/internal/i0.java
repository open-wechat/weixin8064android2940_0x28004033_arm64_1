package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.Iterator;
import java.util.LinkedList;
import s65.q1;
import s65.q3;

/* loaded from: classes2.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j0 f102144d;

    /* renamed from: e */
    public final /* synthetic */ q3 f102145e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, q3 q3Var) {
        super(0);
        this.f102144d = j0Var;
        this.f102145e = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f102144d.f102147a;
        q3 q3Var = this.f102145e;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((q1) it.next()).onPreFinishRefresh(q3Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
