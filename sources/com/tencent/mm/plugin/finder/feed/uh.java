package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class uh extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f103325a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wh f103326b;

    public uh(wh whVar) {
        this.f103326b = whVar;
    }

    @Override // s65.m0
    public boolean d() {
        return false;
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
                d52.b bVar = obj instanceof d52.b ? (d52.b) obj : null;
                if (bVar != null) {
                    HashSet hashSet = this.f103325a;
                    if (!hashSet.contains(Long.valueOf(bVar.getItemId()))) {
                        StringBuilder sb6 = new StringBuilder("onChildExposeChanged:");
                        sb6.append(s0Var.getAdapterPosition());
                        sb6.append(",feedId:");
                        sb6.append(bVar.getItemId());
                        sb6.append(",commentScene:");
                        wh whVar = this.f103326b;
                        sb6.append(wh.g(whVar));
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", sb6.toString(), null);
                        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
                        String strG = wh.g(whVar);
                        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
                        String strC = fx1.b.c();
                        long jL = bVar.f208196d.l();
                        lf0.g gVar = new lf0.g();
                        gVar.h("feedid", ah0.v.t(jL));
                        String string = gVar.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        z3Var.a(strG, "", strC, "person_page_message_page_message", string);
                        hashSet.add(Long.valueOf(bVar.getItemId()));
                    }
                }
            }
        }
    }
}
