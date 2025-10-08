package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes6.dex */
public final class j5 extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f104428a = new HashSet();

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        zw2 zw2Var;
        String string;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                qd2.m mVar = obj instanceof qd2.m ? (qd2.m) obj : null;
                if (mVar != null) {
                    ny2 ny2Var = mVar.f335603d;
                    zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
                    if ((zw2Var2 != null && zw2Var2.getInteger(13) == 1) && (zw2Var = (zw2) ny2Var.getCustom(1)) != null && (string = zw2Var.getString(0)) != null) {
                        HashSet hashSet = this.f104428a;
                        if (!hashSet.contains(string)) {
                            hashSet.add(string);
                            com.tencent.mm.plugin.finder.assist.x2.f97169a.g(1, string);
                        }
                    }
                }
            }
        }
    }
}
