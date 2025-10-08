package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes3.dex */
public final class sh implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wh f103157d;

    public sh(wh whVar) {
        this.f103157d = whVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX >= 0) {
            wh whVar = this.f103157d;
            if (iX >= whVar.f105122d.f101335o.size()) {
                return;
            }
            kh khVar = whVar.f105122d;
            Object obj = khVar.f101335o.get(iX);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            d52.b bVar = (d52.b) obj;
            lh lhVar = whVar.f105123e;
            d52.c mention = bVar.f208196d;
            if (lhVar != null) {
                kotlin.jvm.internal.o.g(mention, "mention");
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", "onClick " + iX + " id:" + mention.i() + " commentId:" + mention.a(), null);
            int i17 = khVar.f101327d == 1 ? 7 : 5;
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa.c3((dz0.pa) mVarC, mention.l(), mention.m(), i17, khVar.f101327d, "", true, null, null, 0L, null, false, false, null, null, 0, null, 57280, null).j().K(new mh(i17));
            com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
            String strG = wh.g(whVar);
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            long jL = bVar.f208196d.l();
            lf0.g gVar = new lf0.g();
            gVar.h("feedid", ah0.v.t(jL));
            String string = gVar.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            z3Var.b(strG, strC, "person_page_message_page_message", string);
        }
    }
}
