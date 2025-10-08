package com.tencent.mm.plugin.card.ui.v3;

import java.util.Iterator;
import tw4.g4;
import tw4.o4;
import wq4.yr;
import wq4.zr;

/* loaded from: classes4.dex */
public final class n0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponCardListUI f89968d;

    public n0(CouponCardListUI couponCardListUI) {
        this.f89968d = couponCardListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        zr zrVar = this.f89968d.D;
        kotlin.jvm.internal.o.d(zrVar);
        Iterator it = zrVar.f416345d.iterator();
        while (it.hasNext()) {
            yr yrVar = (yr) it.next();
            g4Var.add(0, yrVar.f415437d, 1, yrVar.f415439f);
        }
    }
}
