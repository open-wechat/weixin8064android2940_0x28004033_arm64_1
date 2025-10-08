package kr;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.l3;
import g4.o1;
import g4.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class k extends l3 {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f293690s;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f293691h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f293692i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f293693j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f293694k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f293695l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f293696m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f293697n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f293698o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f293699p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f293700q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f293701r = new ArrayList();

    public void D(h3 h3Var) {
        View view = h3Var.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f293698o.add(h3Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m()).setListener(new e(this, h3Var, view, viewPropertyAnimatorAnimate)).start();
    }

    public void E(h3 h3Var) {
        View view = h3Var.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f293700q.add(h3Var);
        viewPropertyAnimatorAnimate.setDuration(n()).alpha(0.0f).setListener(new d(this, h3Var, viewPropertyAnimatorAnimate, view)).start();
    }

    public void F(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((h3) list.get(size)).itemView.animate().cancel();
        }
    }

    public void G() {
        if (o()) {
            return;
        }
        i();
    }

    public final void H(List list, h3 h3Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = (i) list.get(size);
            if (I(iVar, h3Var) && iVar.f293679a == null && iVar.f293680b == null) {
                list.remove(iVar);
            }
        }
    }

    public final boolean I(i iVar, h3 h3Var) {
        if (iVar.f293680b == h3Var) {
            iVar.f293680b = null;
        } else {
            if (iVar.f293679a != h3Var) {
                return false;
            }
            iVar.f293679a = null;
        }
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/feature/anim/DefaultItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/feature/anim/DefaultItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        h3Var.itemView.setTranslationX(0.0f);
        h3Var.itemView.setTranslationY(0.0f);
        h(h3Var);
        return true;
    }

    public void J(h3 h3Var) {
        if (f293690s == null) {
            f293690s = new ValueAnimator().getInterpolator();
        }
        h3Var.itemView.animate().setInterpolator(f293690s);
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
        ArrayList arrayList = this.f293693j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j) arrayList.get(size)).f293685a == h3Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                x(h3Var);
                arrayList.remove(size);
            }
        }
        H(this.f293694k, h3Var);
        float f16 = 1.0f;
        if (this.f293691h.remove(h3Var)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            y(h3Var);
        }
        if (this.f293692i.remove(h3Var)) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
        }
        ArrayList arrayList4 = this.f293697n;
        int size2 = arrayList4.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size2);
            H(arrayList5, h3Var);
            if (arrayList5.isEmpty()) {
                arrayList4.remove(size2);
            }
        }
        ArrayList arrayList6 = this.f293696m;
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
                if (((j) arrayList7.get(size4)).f293685a == h3Var) {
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
        ArrayList arrayList8 = this.f293695l;
        int size5 = arrayList8.size() - 1;
        while (size5 >= 0) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size5);
            if (arrayList9.remove(h3Var)) {
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList10.add(Float.valueOf(f16));
                Collections.reverse(arrayList10);
                ie0.a.d(view, arrayList10.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                h(h3Var);
                if (arrayList9.isEmpty()) {
                    arrayList8.remove(size5);
                }
            }
            size5--;
            f16 = 1.0f;
        }
        this.f293700q.remove(h3Var);
        this.f293698o.remove(h3Var);
        this.f293701r.remove(h3Var);
        this.f293699p.remove(h3Var);
        G();
    }

    @Override // androidx.recyclerview.widget.k2
    public void k() {
        float f16;
        ArrayList arrayList = this.f293693j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = (j) arrayList.get(size);
            View view = jVar.f293685a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            x(jVar.f293685a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f293691h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            y((h3) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f293692i;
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
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
            arrayList3.remove(size3);
            size3--;
        }
        ArrayList arrayList5 = this.f293694k;
        int size4 = arrayList5.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            i iVar = (i) arrayList5.get(size4);
            h3 h3Var2 = iVar.f293679a;
            if (h3Var2 != null) {
                I(iVar, h3Var2);
            }
            h3 h3Var3 = iVar.f293680b;
            if (h3Var3 != null) {
                I(iVar, h3Var3);
            }
        }
        arrayList5.clear();
        if (!o()) {
            return;
        }
        ArrayList arrayList6 = this.f293696m;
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
                    j jVar2 = (j) arrayList7.get(size6);
                    View view3 = jVar2.f293685a.itemView;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    x(jVar2.f293685a);
                    arrayList7.remove(size6);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(arrayList7);
                    }
                }
            }
        }
        ArrayList arrayList8 = this.f293695l;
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
                ie0.a.d(view4, arrayList10.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view4.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view4, "com/tencent/mm/feature/anim/DefaultItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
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
        ArrayList arrayList11 = this.f293697n;
        int size9 = arrayList11.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                F(this.f293700q);
                F(this.f293699p);
                F(this.f293698o);
                F(this.f293701r);
                i();
                return;
            }
            ArrayList arrayList12 = (ArrayList) arrayList11.get(size9);
            int size10 = arrayList12.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    i iVar2 = (i) arrayList12.get(size10);
                    h3 h3Var5 = iVar2.f293679a;
                    if (h3Var5 != null) {
                        I(iVar2, h3Var5);
                    }
                    h3 h3Var6 = iVar2.f293680b;
                    if (h3Var6 != null) {
                        I(iVar2, h3Var6);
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
        return (this.f293692i.isEmpty() && this.f293694k.isEmpty() && this.f293693j.isEmpty() && this.f293691h.isEmpty() && this.f293699p.isEmpty() && this.f293700q.isEmpty() && this.f293698o.isEmpty() && this.f293701r.isEmpty() && this.f293696m.isEmpty() && this.f293695l.isEmpty() && this.f293697n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.k2
    public void s() {
        ArrayList arrayList = this.f293691h;
        boolean z16 = !arrayList.isEmpty();
        ArrayList arrayList2 = this.f293693j;
        boolean z17 = !arrayList2.isEmpty();
        ArrayList arrayList3 = this.f293694k;
        boolean z18 = !arrayList3.isEmpty();
        ArrayList arrayList4 = this.f293692i;
        boolean z19 = !arrayList4.isEmpty();
        if (z16 || z17 || z19 || z18) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                E((h3) it.next());
            }
            arrayList.clear();
            if (z17) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.f293696m.add(arrayList5);
                arrayList2.clear();
                a aVar = new a(this, arrayList5);
                if (z16) {
                    View view = ((j) arrayList5.get(0)).f293685a.itemView;
                    long jN = n();
                    WeakHashMap weakHashMap = o1.f235921a;
                    x0.n(view, aVar, jN);
                } else {
                    aVar.run();
                }
            }
            if (z18) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.f293697n.add(arrayList6);
                arrayList3.clear();
                b bVar = new b(this, arrayList6);
                if (z16) {
                    View view2 = ((i) arrayList6.get(0)).f293679a.itemView;
                    long jN2 = n();
                    WeakHashMap weakHashMap2 = o1.f235921a;
                    x0.n(view2, bVar, jN2);
                } else {
                    bVar.run();
                }
            }
            if (z19) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.f293695l.add(arrayList7);
                arrayList4.clear();
                c cVar = new c(this, arrayList7);
                if (!z16 && !z17 && !z18) {
                    cVar.run();
                    return;
                }
                View view3 = ((h3) arrayList7.get(0)).itemView;
                long jL = l();
                WeakHashMap weakHashMap3 = o1.f235921a;
                x0.n(view3, cVar, jL);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean t(h3 h3Var) {
        J(h3Var);
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f293692i.add(h3Var);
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
        J(h3Var);
        int i26 = (int) ((i18 - i16) - translationX);
        int i27 = (int) ((i19 - i17) - translationY);
        h3Var.itemView.setTranslationX(translationX);
        h3Var.itemView.setTranslationY(translationY);
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(alpha));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/feature/anim/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (h3Var2 != null) {
            J(h3Var2);
            h3Var2.itemView.setTranslationX(-i26);
            h3Var2.itemView.setTranslationY(-i27);
            View view2 = h3Var2.itemView;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/feature/anim/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/feature/anim/DefaultItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f293694k.add(new i(h3Var, h3Var2, i16, i17, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean v(h3 h3Var, int i16, int i17, int i18, int i19) {
        View view = h3Var.itemView;
        int translationX = i16 + ((int) view.getTranslationX());
        int translationY = i17 + ((int) h3Var.itemView.getTranslationY());
        J(h3Var);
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
        this.f293693j.add(new j(h3Var, translationX, translationY, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean w(h3 h3Var) {
        J(h3Var);
        this.f293691h.add(h3Var);
        return true;
    }
}
