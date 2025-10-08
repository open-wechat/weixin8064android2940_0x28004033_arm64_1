package com.tencent.mm.xcompat.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public class q extends b2 {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f201231s;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f201232h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f201233i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f201234j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f201235k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f201236l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f201237m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f201238n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f201239o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f201240p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f201241q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f201242r = new ArrayList();

    @Override // com.tencent.mm.xcompat.recyclerview.widget.b1
    public void d(y1 y1Var) {
        View view = y1Var.f201325d;
        view.animate().cancel();
        ArrayList arrayList = this.f201234j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((p) arrayList.get(size)).f201225a == y1Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(y1Var);
                arrayList.remove(size);
            }
        }
        j(this.f201235k, y1Var);
        float f16 = 1.0f;
        if (this.f201232h.remove(y1Var)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            c(y1Var);
        }
        if (this.f201233i.remove(y1Var)) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            c(y1Var);
        }
        ArrayList arrayList4 = this.f201238n;
        for (int size2 = arrayList4.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size2);
            j(arrayList5, y1Var);
            if (arrayList5.isEmpty()) {
                arrayList4.remove(size2);
            }
        }
        ArrayList arrayList6 = this.f201237m;
        for (int size3 = arrayList6.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size3);
            int size4 = arrayList7.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((p) arrayList7.get(size4)).f201225a == y1Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(y1Var);
                    arrayList7.remove(size4);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList8 = this.f201236l;
        int size5 = arrayList8.size() - 1;
        while (size5 >= 0) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size5);
            if (arrayList9.remove(y1Var)) {
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList10.add(Float.valueOf(f16));
                Collections.reverse(arrayList10);
                ie0.a.d(view, arrayList10.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                c(y1Var);
                if (arrayList9.isEmpty()) {
                    arrayList8.remove(size5);
                }
            }
            size5--;
            f16 = 1.0f;
        }
        this.f201241q.remove(y1Var);
        this.f201239o.remove(y1Var);
        this.f201242r.remove(y1Var);
        this.f201240p.remove(y1Var);
        i();
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.b1
    public void e() {
        float f16;
        ArrayList arrayList = this.f201234j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            p pVar = (p) arrayList.get(size);
            View view = pVar.f201225a.f201325d;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(pVar.f201225a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f201232h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c((y1) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f201233i;
        int size3 = arrayList3.size() - 1;
        while (true) {
            f16 = 1.0f;
            if (size3 < 0) {
                break;
            }
            y1 y1Var = (y1) arrayList3.get(size3);
            View view2 = y1Var.f201325d;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            c(y1Var);
            arrayList3.remove(size3);
            size3--;
        }
        ArrayList arrayList5 = this.f201235k;
        int size4 = arrayList5.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            o oVar = (o) arrayList5.get(size4);
            y1 y1Var2 = oVar.f201218a;
            if (y1Var2 != null) {
                k(oVar, y1Var2);
            }
            y1 y1Var3 = oVar.f201219b;
            if (y1Var3 != null) {
                k(oVar, y1Var3);
            }
        }
        arrayList5.clear();
        if (f()) {
            ArrayList arrayList6 = this.f201237m;
            int size5 = arrayList6.size();
            while (true) {
                size5--;
                if (size5 < 0) {
                    break;
                }
                ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
                int size6 = arrayList7.size();
                while (true) {
                    size6--;
                    if (size6 >= 0) {
                        p pVar2 = (p) arrayList7.get(size6);
                        View view3 = pVar2.f201225a.f201325d;
                        view3.setTranslationY(0.0f);
                        view3.setTranslationX(0.0f);
                        c(pVar2.f201225a);
                        arrayList7.remove(size6);
                        if (arrayList7.isEmpty()) {
                            arrayList6.remove(arrayList7);
                        }
                    }
                }
            }
            ArrayList arrayList8 = this.f201236l;
            int size7 = arrayList8.size() - 1;
            while (size7 >= 0) {
                ArrayList arrayList9 = (ArrayList) arrayList8.get(size7);
                int size8 = arrayList9.size() - 1;
                while (size8 >= 0) {
                    y1 y1Var4 = (y1) arrayList9.get(size8);
                    View view4 = y1Var4.f201325d;
                    ArrayList arrayList10 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList10.add(Float.valueOf(f16));
                    Collections.reverse(arrayList10);
                    ie0.a.d(view4, arrayList10.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view4.setAlpha(((Float) arrayList10.get(0)).floatValue());
                    ie0.a.f(view4, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    c(y1Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList8.remove(arrayList9);
                    }
                    size8--;
                    f16 = 1.0f;
                }
                size7--;
                f16 = 1.0f;
            }
            ArrayList arrayList11 = this.f201238n;
            int size9 = arrayList11.size();
            while (true) {
                size9--;
                if (size9 < 0) {
                    break;
                }
                ArrayList arrayList12 = (ArrayList) arrayList11.get(size9);
                int size10 = arrayList12.size();
                while (true) {
                    size10--;
                    if (size10 >= 0) {
                        o oVar2 = (o) arrayList12.get(size10);
                        y1 y1Var5 = oVar2.f201218a;
                        if (y1Var5 != null) {
                            k(oVar2, y1Var5);
                        }
                        y1 y1Var6 = oVar2.f201219b;
                        if (y1Var6 != null) {
                            k(oVar2, y1Var6);
                        }
                        if (arrayList12.isEmpty()) {
                            arrayList11.remove(arrayList12);
                        }
                    }
                }
            }
            h(this.f201241q);
            h(this.f201240p);
            h(this.f201239o);
            h(this.f201242r);
            ArrayList arrayList13 = this.f201084b;
            if (arrayList13.size() <= 0) {
                arrayList13.clear();
            } else {
                s.e.a(arrayList13.get(0));
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.b1
    public boolean f() {
        return (this.f201233i.isEmpty() && this.f201235k.isEmpty() && this.f201234j.isEmpty() && this.f201232h.isEmpty() && this.f201240p.isEmpty() && this.f201241q.isEmpty() && this.f201239o.isEmpty() && this.f201242r.isEmpty() && this.f201237m.isEmpty() && this.f201236l.isEmpty() && this.f201238n.isEmpty()) ? false : true;
    }

    @Override // com.tencent.mm.xcompat.recyclerview.widget.b2
    public boolean g(y1 y1Var, int i16, int i17, int i18, int i19) {
        View view = y1Var.f201325d;
        int translationX = i16 + ((int) view.getTranslationX());
        int translationY = i17 + ((int) y1Var.f201325d.getTranslationY());
        l(y1Var);
        int i26 = i18 - translationX;
        int i27 = i19 - translationY;
        if (i26 == 0 && i27 == 0) {
            c(y1Var);
            return false;
        }
        if (i26 != 0) {
            view.setTranslationX(-i26);
        }
        if (i27 != 0) {
            view.setTranslationY(-i27);
        }
        this.f201234j.add(new p(y1Var, translationX, translationY, i18, i19));
        return true;
    }

    public void h(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((y1) list.get(size)).f201325d.animate().cancel();
        }
    }

    public void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f201084b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            s.e.a(arrayList.get(0));
            throw null;
        }
    }

    public final void j(List list, y1 y1Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            o oVar = (o) list.get(size);
            if (k(oVar, y1Var) && oVar.f201218a == null && oVar.f201219b == null) {
                list.remove(oVar);
            }
        }
    }

    public final boolean k(o oVar, y1 y1Var) {
        if (oVar.f201219b == y1Var) {
            oVar.f201219b = null;
        } else {
            if (oVar.f201218a != y1Var) {
                return false;
            }
            oVar.f201218a = null;
        }
        View view = y1Var.f201325d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$ChangeInfo;Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/xcompat/recyclerview/widget/DefaultItemAnimator$ChangeInfo;Lcom/tencent/mm/xcompat/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = y1Var.f201325d;
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        c(y1Var);
        return true;
    }

    public final void l(y1 y1Var) {
        if (f201231s == null) {
            f201231s = new ValueAnimator().getInterpolator();
        }
        y1Var.f201325d.animate().setInterpolator(f201231s);
        d(y1Var);
    }
}
