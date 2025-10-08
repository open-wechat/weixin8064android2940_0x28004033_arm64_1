package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public abstract class b2 extends b1 {

    /* renamed from: g */
    public final boolean f201089g = true;

    @Override // com.tencent.mm.xcompat.recyclerview.widget.b1
    public boolean a(y1 y1Var, y1 y1Var2, a1 a1Var, a1 a1Var2) {
        int i16;
        int i17;
        int i18 = a1Var.f201071a;
        int i19 = a1Var.f201072b;
        if (y1Var2.y()) {
            int i26 = a1Var.f201071a;
            i17 = a1Var.f201072b;
            i16 = i26;
        } else {
            i16 = a1Var2.f201071a;
            i17 = a1Var2.f201072b;
        }
        q qVar = (q) this;
        if (y1Var == y1Var2) {
            return qVar.g(y1Var, i18, i19, i16, i17);
        }
        float translationX = y1Var.f201325d.getTranslationX();
        View view = y1Var.f201325d;
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        qVar.l(y1Var);
        int i27 = (int) ((i16 - i18) - translationX);
        int i28 = (int) ((i17 - i19) - translationY);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        View view2 = y1Var.f201325d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(alpha));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        qVar.l(y1Var2);
        View view3 = y1Var2.f201325d;
        view3.setTranslationX(-i27);
        view3.setTranslationY(-i28);
        View view4 = y1Var2.f201325d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        qVar.f201235k.add(new o(y1Var, y1Var2, i18, i19, i16, i17));
        return true;
    }

    public abstract boolean g(y1 y1Var, int i16, int i17, int i18, int i19);
}
