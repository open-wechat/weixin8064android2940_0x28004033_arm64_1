package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class z extends l3 {

    /* renamed from: s */
    public static TimeInterpolator f7985s;

    /* renamed from: h */
    public final ArrayList f7986h = new ArrayList();

    /* renamed from: i */
    public final ArrayList f7987i = new ArrayList();

    /* renamed from: j */
    public final ArrayList f7988j = new ArrayList();

    /* renamed from: k */
    public final ArrayList f7989k = new ArrayList();

    /* renamed from: l */
    public final ArrayList f7990l = new ArrayList();

    /* renamed from: m */
    public final ArrayList f7991m = new ArrayList();

    /* renamed from: n */
    public final ArrayList f7992n = new ArrayList();

    /* renamed from: o */
    public final ArrayList f7993o = new ArrayList();

    /* renamed from: p */
    public final ArrayList f7994p = new ArrayList();

    /* renamed from: q */
    public final ArrayList f7995q = new ArrayList();

    /* renamed from: r */
    public final ArrayList f7996r = new ArrayList();

    public void D(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((h3) list.get(size)).itemView.animate().cancel();
        }
    }

    public void E() {
        if (o()) {
            return;
        }
        i();
    }

    public final void F(List list, h3 h3Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            x xVar = (x) list.get(size);
            if (G(xVar, h3Var) && xVar.f7963a == null && xVar.f7964b == null) {
                list.remove(xVar);
            }
        }
    }

    public final boolean G(x xVar, h3 h3Var) {
        if (xVar.f7964b == h3Var) {
            xVar.f7964b = null;
        } else {
            if (xVar.f7963a != h3Var) {
                return false;
            }
            xVar.f7963a = null;
        }
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "endChangeAnimationIfNecessary", "(Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator", "endChangeAnimationIfNecessary", "(Landroidx/recyclerview/widget/DefaultItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        h3Var.itemView.setTranslationX(0.0f);
        h3Var.itemView.setTranslationY(0.0f);
        h(h3Var);
        return true;
    }

    public final void H(h3 h3Var) {
        if (f7985s == null) {
            f7985s = new ValueAnimator().getInterpolator();
        }
        h3Var.itemView.animate().setInterpolator(f7985s);
        j(h3Var);
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean g(h3 h3Var, List list) {
        return !list.isEmpty() || f(h3Var);
    }

    @Override // androidx.recyclerview.widget.k2
    public void j(h3 h3Var) {
        View view = h3Var.itemView;
        view.animate().cancel();
        ArrayList arrayList = this.f7988j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((y) arrayList.get(size)).f7975a == h3Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                x(h3Var);
                arrayList.remove(size);
            }
        }
        F(this.f7989k, h3Var);
        float f16 = 1.0f;
        if (this.f7986h.remove(h3Var)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            y(h3Var);
        }
        if (this.f7987i.remove(h3Var)) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
        }
        ArrayList arrayList4 = this.f7992n;
        int size2 = arrayList4.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size2);
            F(arrayList5, h3Var);
            if (arrayList5.isEmpty()) {
                arrayList4.remove(size2);
            }
        }
        ArrayList arrayList6 = this.f7991m;
        int size3 = arrayList6.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size3);
            int size4 = arrayList7.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (((y) arrayList7.get(size4)).f7975a == h3Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    x(h3Var);
                    arrayList7.remove(size4);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(size3);
                    }
                }
            }
        }
        ArrayList arrayList8 = this.f7990l;
        int size5 = arrayList8.size() - 1;
        while (size5 >= 0) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size5);
            if (arrayList9.remove(h3Var)) {
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList10.add(Float.valueOf(f16));
                Collections.reverse(arrayList10);
                ie0.a.d(view, arrayList10.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                h(h3Var);
                if (arrayList9.isEmpty()) {
                    arrayList8.remove(size5);
                }
            }
            size5--;
            f16 = 1.0f;
        }
        this.f7995q.remove(h3Var);
        this.f7993o.remove(h3Var);
        this.f7996r.remove(h3Var);
        this.f7994p.remove(h3Var);
        E();
    }

    @Override // androidx.recyclerview.widget.k2
    public void k() {
        float f16;
        ArrayList arrayList = this.f7988j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            y yVar = (y) arrayList.get(size);
            View view = yVar.f7975a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            x(yVar.f7975a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f7986h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            y((h3) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f7987i;
        int size3 = arrayList3.size() - 1;
        while (true) {
            f16 = 1.0f;
            if (size3 < 0) {
                break;
            }
            h3 h3Var = (h3) arrayList3.get(size3);
            View view2 = h3Var.itemView;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view2, "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
            arrayList3.remove(size3);
            size3--;
        }
        ArrayList arrayList5 = this.f7989k;
        int size4 = arrayList5.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            x xVar = (x) arrayList5.get(size4);
            h3 h3Var2 = xVar.f7963a;
            if (h3Var2 != null) {
                G(xVar, h3Var2);
            }
            h3 h3Var3 = xVar.f7964b;
            if (h3Var3 != null) {
                G(xVar, h3Var3);
            }
        }
        arrayList5.clear();
        if (!o()) {
            return;
        }
        ArrayList arrayList6 = this.f7991m;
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
                    y yVar2 = (y) arrayList7.get(size6);
                    View view3 = yVar2.f7975a.itemView;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    x(yVar2.f7975a);
                    arrayList7.remove(size6);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(arrayList7);
                    }
                }
            }
        }
        ArrayList arrayList8 = this.f7990l;
        int size7 = arrayList8.size() - 1;
        while (size7 >= 0) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size7);
            int size8 = arrayList9.size() - 1;
            while (size8 >= 0) {
                h3 h3Var4 = (h3) arrayList9.get(size8);
                View view4 = h3Var4.itemView;
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList10.add(Float.valueOf(f16));
                Collections.reverse(arrayList10);
                ie0.a.d(view4, arrayList10.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view4.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view4, "androidx/recyclerview/widget/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                h(h3Var4);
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
        ArrayList arrayList11 = this.f7992n;
        int size9 = arrayList11.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                D(this.f7995q);
                D(this.f7994p);
                D(this.f7993o);
                D(this.f7996r);
                i();
                return;
            }
            ArrayList arrayList12 = (ArrayList) arrayList11.get(size9);
            int size10 = arrayList12.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    x xVar2 = (x) arrayList12.get(size10);
                    h3 h3Var5 = xVar2.f7963a;
                    if (h3Var5 != null) {
                        G(xVar2, h3Var5);
                    }
                    h3 h3Var6 = xVar2.f7964b;
                    if (h3Var6 != null) {
                        G(xVar2, h3Var6);
                    }
                    if (arrayList12.isEmpty()) {
                        arrayList11.remove(arrayList12);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean o() {
        return (this.f7987i.isEmpty() && this.f7989k.isEmpty() && this.f7988j.isEmpty() && this.f7986h.isEmpty() && this.f7994p.isEmpty() && this.f7995q.isEmpty() && this.f7993o.isEmpty() && this.f7996r.isEmpty() && this.f7991m.isEmpty() && this.f7990l.isEmpty() && this.f7992n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.k2
    public void s() {
        ArrayList arrayList = this.f7986h;
        boolean z16 = !arrayList.isEmpty();
        ArrayList arrayList2 = this.f7988j;
        boolean z17 = !arrayList2.isEmpty();
        ArrayList arrayList3 = this.f7989k;
        boolean z18 = !arrayList3.isEmpty();
        ArrayList arrayList4 = this.f7987i;
        boolean z19 = !arrayList4.isEmpty();
        if (z16 || z17 || z19 || z18) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h3 h3Var = (h3) it.next();
                View view = h3Var.itemView;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                this.f7995q.add(h3Var);
                viewPropertyAnimatorAnimate.setDuration(this.f7810d).alpha(0.0f).setListener(new s(this, h3Var, viewPropertyAnimatorAnimate, view)).start();
            }
            arrayList.clear();
            if (z17) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.f7991m.add(arrayList5);
                arrayList2.clear();
                p pVar = new p(this, arrayList5);
                if (z16) {
                    View view2 = ((y) arrayList5.get(0)).f7975a.itemView;
                    long j16 = this.f7810d;
                    WeakHashMap weakHashMap = g4.o1.f235921a;
                    g4.x0.n(view2, pVar, j16);
                } else {
                    pVar.run();
                }
            }
            if (z18) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.f7992n.add(arrayList6);
                arrayList3.clear();
                q qVar = new q(this, arrayList6);
                if (z16) {
                    View view3 = ((x) arrayList6.get(0)).f7963a.itemView;
                    long j17 = this.f7810d;
                    WeakHashMap weakHashMap2 = g4.o1.f235921a;
                    g4.x0.n(view3, qVar, j17);
                } else {
                    qVar.run();
                }
            }
            if (z19) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.f7990l.add(arrayList7);
                arrayList4.clear();
                r rVar = new r(this, arrayList7);
                if (!z16 && !z17 && !z18) {
                    rVar.run();
                    return;
                }
                long jMax = (z16 ? this.f7810d : 0L) + Math.max(z17 ? this.f7811e : 0L, z18 ? this.f7812f : 0L);
                View view4 = ((h3) arrayList7.get(0)).itemView;
                WeakHashMap weakHashMap3 = g4.o1.f235921a;
                g4.x0.n(view4, rVar, jMax);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean t(h3 h3Var) {
        H(h3Var);
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f7987i.add(h3Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean u(h3 h3Var, h3 h3Var2, int i16, int i17, int i18, int i19) {
        if (h3Var == h3Var2) {
            return v(h3Var, i16, i17, i18, i19);
        }
        float translationX = h3Var.itemView.getTranslationX();
        float translationY = h3Var.itemView.getTranslationY();
        float alpha = h3Var.itemView.getAlpha();
        H(h3Var);
        int i26 = (int) ((i18 - i16) - translationX);
        int i27 = (int) ((i19 - i17) - translationY);
        h3Var.itemView.setTranslationX(translationX);
        h3Var.itemView.setTranslationY(translationY);
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(alpha));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (h3Var2 != null) {
            H(h3Var2);
            h3Var2.itemView.setTranslationX(-i26);
            h3Var2.itemView.setTranslationY(-i27);
            View view2 = h3Var2.itemView;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "androidx/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "androidx/recyclerview/widget/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f7989k.add(new x(h3Var, h3Var2, i16, i17, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean v(h3 h3Var, int i16, int i17, int i18, int i19) {
        View view = h3Var.itemView;
        int translationX = i16 + ((int) view.getTranslationX());
        int translationY = i17 + ((int) h3Var.itemView.getTranslationY());
        H(h3Var);
        int i26 = i18 - translationX;
        int i27 = i19 - translationY;
        if (i26 == 0 && i27 == 0) {
            x(h3Var);
            return false;
        }
        if (i26 != 0) {
            view.setTranslationX(-i26);
        }
        if (i27 != 0) {
            view.setTranslationY(-i27);
        }
        this.f7988j.add(new y(h3Var, translationX, translationY, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean w(h3 h3Var) {
        H(h3Var);
        this.f7986h.add(h3Var);
        return true;
    }
}
