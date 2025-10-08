package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201224d;

    public o0(RecyclerView recyclerView) {
        this.f201224d = recyclerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        RecyclerView recyclerView = this.f201224d;
        b1 b1Var = recyclerView.S;
        if (b1Var != null) {
            q qVar = (q) b1Var;
            ArrayList arrayList = qVar.f201232h;
            boolean z16 = !arrayList.isEmpty();
            ArrayList arrayList2 = qVar.f201234j;
            boolean z17 = !arrayList2.isEmpty();
            ArrayList arrayList3 = qVar.f201235k;
            boolean z18 = !arrayList3.isEmpty();
            ArrayList arrayList4 = qVar.f201233i;
            boolean z19 = !arrayList4.isEmpty();
            if (z16 || z17 || z19 || z18) {
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    j16 = qVar.f201086d;
                    if (!zHasNext) {
                        break;
                    }
                    y1 y1Var = (y1) it.next();
                    View view = y1Var.f201325d;
                    ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                    qVar.f201241q.add(y1Var);
                    viewPropertyAnimatorAnimate.setDuration(j16).alpha(0.0f).setListener(new j(qVar, y1Var, viewPropertyAnimatorAnimate, view)).start();
                    it = it;
                }
                arrayList.clear();
                if (z17) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.addAll(arrayList2);
                    qVar.f201237m.add(arrayList5);
                    arrayList2.clear();
                    g gVar = new g(qVar, arrayList5);
                    if (z16) {
                        View view2 = ((p) arrayList5.get(0)).f201225a.f201325d;
                        WeakHashMap weakHashMap = g4.o1.f235921a;
                        g4.x0.n(view2, gVar, j16);
                    } else {
                        gVar.run();
                    }
                }
                if (z18) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.addAll(arrayList3);
                    qVar.f201238n.add(arrayList6);
                    arrayList3.clear();
                    h hVar = new h(qVar, arrayList6);
                    if (z16) {
                        View view3 = ((o) arrayList6.get(0)).f201218a.f201325d;
                        WeakHashMap weakHashMap2 = g4.o1.f235921a;
                        g4.x0.n(view3, hVar, j16);
                    } else {
                        hVar.run();
                    }
                }
                if (z19) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.addAll(arrayList4);
                    qVar.f201236l.add(arrayList7);
                    arrayList4.clear();
                    i iVar = new i(qVar, arrayList7);
                    if (z16 || z17 || z18) {
                        if (!z16) {
                            j16 = 0;
                        }
                        long jMax = j16 + Math.max(z17 ? qVar.f201087e : 0L, z18 ? qVar.f201088f : 0L);
                        View view4 = ((y1) arrayList7.get(0)).f201325d;
                        WeakHashMap weakHashMap3 = g4.o1.f235921a;
                        g4.x0.n(view4, iVar, jMax);
                    } else {
                        iVar.run();
                    }
                }
            }
        }
        recyclerView.E1 = false;
    }
}
