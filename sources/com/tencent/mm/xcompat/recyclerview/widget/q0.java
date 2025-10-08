package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class q0 implements k2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201243a;

    public q0(RecyclerView recyclerView) {
        this.f201243a = recyclerView;
    }

    public void a(y1 y1Var, a1 a1Var, a1 a1Var2) {
        boolean zG;
        int i16;
        int i17;
        RecyclerView recyclerView = this.f201243a;
        recyclerView.getClass();
        y1Var.x(false);
        b2 b2Var = (b2) recyclerView.S;
        b2Var.getClass();
        if (a1Var == null || ((i16 = a1Var.f201071a) == (i17 = a1Var2.f201071a) && a1Var.f201072b == a1Var2.f201072b)) {
            q qVar = (q) b2Var;
            qVar.l(y1Var);
            View view = y1Var.f201325d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "animateAdd", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "animateAdd", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            qVar.f201233i.add(y1Var);
            zG = true;
        } else {
            zG = b2Var.g(y1Var, i16, a1Var.f201072b, i17, a1Var2.f201072b);
        }
        if (zG) {
            recyclerView.S();
        }
    }

    public void b(y1 y1Var, a1 a1Var, a1 a1Var2) {
        boolean zG;
        RecyclerView recyclerView = this.f201243a;
        recyclerView.f201014f.k(y1Var);
        recyclerView.g(y1Var);
        y1Var.x(false);
        b2 b2Var = (b2) recyclerView.S;
        b2Var.getClass();
        int i16 = a1Var.f201071a;
        int i17 = a1Var.f201072b;
        View view = y1Var.f201325d;
        int left = a1Var2 == null ? view.getLeft() : a1Var2.f201071a;
        int top = a1Var2 == null ? view.getTop() : a1Var2.f201072b;
        if (y1Var.r() || (i16 == left && i17 == top)) {
            q qVar = (q) b2Var;
            qVar.l(y1Var);
            qVar.f201232h.add(y1Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = b2Var.g(y1Var, i16, i17, left, top);
        }
        if (zG) {
            recyclerView.S();
        }
    }

    public void c(y1 y1Var) {
        RecyclerView recyclerView = this.f201243a;
        g1 g1Var = recyclerView.f201031t;
        View view = y1Var.f201325d;
        f fVar = g1Var.f201143a;
        r0 r0Var = (r0) fVar.f201129a;
        int iIndexOfChild = r0Var.f201245a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (fVar.f201130b.f(iIndexOfChild)) {
                fVar.k(view);
            }
            r0Var.b(iIndexOfChild);
        }
        recyclerView.f201014f.g(view);
    }
}
