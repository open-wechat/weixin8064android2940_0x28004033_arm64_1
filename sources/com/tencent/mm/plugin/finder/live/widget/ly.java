package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ry1;

/* loaded from: classes.dex */
public final class ly implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qy f112454d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f112455e;

    public ly(qy qyVar, LinkedList linkedList) {
        this.f112454d = qyVar;
        this.f112455e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        View view;
        qy qyVar = this.f112454d;
        if (qyVar.X) {
            return;
        }
        qyVar.X = true;
        if (qyVar.Y) {
            return;
        }
        LinkedList linkedList = this.f112455e;
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (!md2.k4.f304092a.y1((ry1) next)) {
                    break;
                }
            }
        }
        ry1 ry1Var = (ry1) next;
        if (ry1Var != null) {
            Integer numValueOf = Integer.valueOf(linkedList.indexOf(ry1Var));
            int iIntValue = numValueOf.intValue();
            if (!(iIntValue >= 0 && iIntValue < linkedList.size())) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (!(qyVar.R().f237763e != numValueOf.intValue())) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue2 = numValueOf.intValue();
                    RecyclerView recyclerView = qyVar.N;
                    if (recyclerView == null) {
                        kotlin.jvm.internal.o.o("timeRv");
                        throw null;
                    }
                    androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(iIntValue2);
                    if (h3VarO0 == null || (view = h3VarO0.itemView) == null) {
                        return;
                    }
                    view.performClick();
                }
            }
        }
    }
}
