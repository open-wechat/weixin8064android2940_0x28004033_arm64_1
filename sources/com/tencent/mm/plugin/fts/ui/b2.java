package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class b2 implements Runnable {

    /* renamed from: d */
    public final is2.k f129706d;

    /* renamed from: e */
    public final /* synthetic */ d2 f129707e;

    public b2(d2 d2Var, is2.k unit, String query) {
        kotlin.jvm.internal.o.g(unit, "unit");
        kotlin.jvm.internal.o.g(query, "query");
        this.f129707e = d2Var;
        this.f129706d = unit;
    }

    @Override // java.lang.Runnable
    public void run() {
        d2 d2Var = this.f129707e;
        LinkedList linkedList = d2Var.f129732q;
        if (linkedList != null) {
            if (!d2Var.f129733r && ((is2.k) linkedList.get(linkedList.size() - 1)).getType() == this.f129706d.getType()) {
                d2Var.f129733r = true;
            }
            LinkedList linkedList2 = d2Var.f129732q;
            Iterator it = linkedList2.iterator();
            int iE = 0;
            int iJ = 0;
            while (it.hasNext()) {
                iJ = ((is2.k) it.next()).j(iJ);
            }
            d2Var.p(iJ);
            d2Var.notifyDataSetChanged();
            d2Var.l(iJ, d2Var.f129733r);
            if (d2Var.f129733r) {
                if (linkedList2 != null) {
                    Iterator it5 = linkedList2.iterator();
                    while (it5.hasNext()) {
                        iE += ((is2.k) it5.next()).e();
                    }
                }
                ts2.j.f366826e = iE;
                KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
                kFContactSessionSearchLogStruct.q(ts2.j.f366824c);
                kFContactSessionSearchLogStruct.f55709d = 5L;
                kFContactSessionSearchLogStruct.f55710e = ts2.j.f366823b;
                kFContactSessionSearchLogStruct.p(ts2.j.f366825d);
                kFContactSessionSearchLogStruct.f55712g = ts2.j.f366826e;
                kFContactSessionSearchLogStruct.k();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
            }
        }
    }
}
