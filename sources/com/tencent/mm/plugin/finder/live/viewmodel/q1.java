package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.by2;
import wq4.cy2;

/* loaded from: classes7.dex */
public final class q1 extends s65.m0 {

    /* renamed from: a */
    public final HashSet f110882a = new HashSet();

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        qd2.k kVar;
        by2 by2Var;
        String string;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            od2.a aVar = h3Var instanceof od2.a ? (od2.a) h3Var : null;
            if (aVar != null && (kVar = aVar.f317969g) != null) {
                cy2 cy2Var = kVar.f335596d;
                by2 by2Var2 = (by2) cy2Var.getCustom(1);
                if ((by2Var2 != null && by2Var2.getInteger(10) == 1) && (by2Var = (by2) cy2Var.getCustom(1)) != null && (string = by2Var.getString(0)) != null) {
                    HashSet hashSet = this.f110882a;
                    if (!hashSet.contains(string)) {
                        hashSet.add(string);
                        com.tencent.mm.plugin.finder.assist.x2.f97169a.g(4, string);
                    }
                }
            }
        }
    }
}
