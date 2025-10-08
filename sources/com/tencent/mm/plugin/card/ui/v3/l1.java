package com.tencent.mm.plugin.card.ui.v3;

import java.util.Iterator;
import tw4.g4;
import tw4.o4;
import wq4.yr;
import wq4.zr;

/* loaded from: classes4.dex */
public final class l1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89961d;

    public l1(VipCardListUI vipCardListUI) {
        this.f89961d = vipCardListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        zr zrVar = this.f89961d.F;
        kotlin.jvm.internal.o.d(zrVar);
        Iterator it = zrVar.f416345d.iterator();
        while (it.hasNext()) {
            yr yrVar = (yr) it.next();
            g4Var.add(0, yrVar.f415437d, 1, yrVar.f415439f);
        }
    }
}
