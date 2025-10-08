package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.zw2;

/* loaded from: classes.dex */
public final class zo extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f113823a = new HashSet();

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        String string;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                zw2 zw2Var = obj instanceof zw2 ? (zw2) obj : null;
                if (zw2Var != null && zw2Var.getInteger(13) == 1 && (string = zw2Var.getString(0)) != null) {
                    HashSet hashSet = this.f113823a;
                    if (!hashSet.contains(string)) {
                        hashSet.add(string);
                        com.tencent.mm.plugin.finder.assist.x2.f97169a.g(1, string);
                    }
                }
            }
        }
    }
}
