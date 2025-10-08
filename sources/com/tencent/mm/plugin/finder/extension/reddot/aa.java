package com.tencent.mm.plugin.finder.extension.reddot;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class aa extends s65.m0 {
    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                sf2.j5 j5Var = obj instanceof sf2.j5 ? (sf2.j5) obj : null;
                if (j5Var != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderShareStreamRedDotHelper", "feed " + ah0.v.t(j5Var.getItemId()) + " exposed!", null);
                    HashSet hashSet = ba.f99620b;
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    ba.f99620b = hashSet;
                    hashSet.add(Long.valueOf(j5Var.getItemId()));
                }
            }
        }
    }
}
