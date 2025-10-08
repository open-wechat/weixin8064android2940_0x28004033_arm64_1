package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.x46;

/* loaded from: classes9.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final is2.k f129766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f129767e;

    public h2(f2 f2Var, is2.k kVar, String str) {
        this.f129767e = f2Var;
        this.f129766d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iJ;
        x46 x46Var;
        f2 f2Var = this.f129767e;
        boolean z16 = f2Var.F;
        is2.k kVar = this.f129766d;
        if (!z16) {
            List list = f2Var.f129743q;
            if (((is2.k) ((LinkedList) list).get(((LinkedList) list).size() - 1)).getType() == kVar.getType()) {
                f2Var.F = true;
            }
        }
        f2Var.f129744r.B = f2Var.F;
        Iterator it = f2Var.f129743q.iterator();
        int iJ2 = 0;
        while (it.hasNext()) {
            iJ2 = ((is2.k) it.next()).j(iJ2);
        }
        ts2.k kVar2 = f2Var.f129744r;
        ((ArrayList) kVar2.M).addAll(kVar.i(kVar2.f366829b));
        if ((kVar instanceof ws2.x) && !((ws2.x) kVar).f416924n) {
            f2Var.f129747u = false;
            f2Var.f129748v = iJ2;
        }
        if (f2Var.f129747u) {
            f2Var.p(iJ2);
            f2Var.notifyDataSetChanged();
        }
        f2Var.l(iJ2, f2Var.F);
        if (f2Var.F) {
            f2Var.f129744r.f366830c = kc.c();
        }
        if (f2Var.F) {
            if (iJ2 == f2Var.f129748v) {
                iJ = 0;
                for (is2.k kVar3 : f2Var.f129743q) {
                    if (kVar3 instanceof ws2.x) {
                        ((ws2.x) kVar3).f416924n = true;
                        f2Var.f129744r.K = f2Var.t(iJ);
                    }
                    iJ = kVar3.j(iJ);
                }
                f2Var.f129744r.f(iJ);
                f2Var.getClass();
                f2Var.v(true, false);
            } else {
                iJ = 0;
                for (is2.k kVar4 : f2Var.f129743q) {
                    iJ = kVar4.j(iJ);
                    if (kVar4 instanceof ws2.x) {
                        f2Var.f129744r.K = f2Var.t(iJ);
                        ws2.x xVar = (ws2.x) kVar4;
                        ts2.k searchStaticsObj = f2Var.f129744r;
                        kotlin.jvm.internal.o.g(searchStaticsObj, "searchStaticsObj");
                        Context context = xVar.f272324e;
                        if (context instanceof BaseMvvmActivity) {
                            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity");
                            ft4.f stateCenter = ((BaseMvvmActivity) context).getStateCenter();
                            if (stateCenter != null) {
                                String str = xVar.f416922i;
                                if (str == null) {
                                    str = "";
                                }
                                String str2 = str;
                                long j16 = xVar.f416923m;
                                LinkedList linkedList = xVar.f416926p;
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                }
                                stateCenter.v(new tc0.e(str2, j16, linkedList, xVar.f416929s));
                            }
                        }
                        int i16 = xVar.f416930t != 0 ? 3 : 2;
                        if (xVar.f416926p != null && (!r6.isEmpty())) {
                            String str3 = xVar.f416922i;
                            LinkedList linkedList2 = xVar.f416926p;
                            com.tencent.mm.plugin.fts.ui.widget.w0.a(str3, searchStaticsObj, 0, "", "", "", (linkedList2 == null || (x46Var = (x46) linkedList2.get(0)) == null) ? null : x46Var.f414010e, i16);
                        }
                    }
                }
                f2Var.f129744r.f(iJ);
                f2Var.getClass();
                f2Var.v(false, false);
            }
            f2Var.p(iJ);
            f2Var.notifyDataSetChanged();
        }
    }
}
