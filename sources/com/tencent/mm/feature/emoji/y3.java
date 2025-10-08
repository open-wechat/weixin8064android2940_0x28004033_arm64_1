package com.tencent.mm.feature.emoji;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ z3 f62729d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(z3 z3Var) {
        super(0);
        this.f62729d = z3Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f62729d.getClass();
        LinkedList linkedList = new LinkedList();
        byte[] bArrX0 = com.tencent.mm.storage.r4.f().e().x0("cache_type_send_list");
        if (bArrX0 != null) {
            linkedList.addAll(wk5.n0.b0(new String(bArrX0, wk5.c.f393260a), new String[]{"_"}, false, 0, 6, null));
        }
        return linkedList;
    }
}
