package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.Iterator;
import java.util.LinkedList;
import s65.q1;

/* loaded from: classes2.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f102108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f102109e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f102110f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(j0 j0Var, int i16, int i17) {
        super(0);
        this.f102108d = j0Var;
        this.f102109e = i16;
        this.f102110f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = this.f102108d.f102147a;
        int i16 = this.f102109e;
        int i17 = this.f102110f;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((q1) it.next()).onItemRangeChanged(i16, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
