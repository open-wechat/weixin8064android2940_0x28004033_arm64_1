package ki1;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.l3;
import g4.o1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class k2 extends l3 {

    /* renamed from: u, reason: collision with root package name */
    public static TimeInterpolator f289787u;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f289788h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f289789i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f289790j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f289791k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f289792l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f289793m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f289794n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f289795o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f289796p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f289797q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f289798r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public i2 f289799s;

    /* renamed from: t, reason: collision with root package name */
    public fi1.c f289800t;

    @Override // androidx.recyclerview.widget.l3
    public void B(h3 h3Var) {
        fi1.c cVar = this.f289800t;
        if (cVar != null) {
            cVar.getClass();
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public void C(h3 h3Var) {
        fi1.c cVar = this.f289800t;
        if (cVar != null) {
            ((p1) cVar).a();
        }
    }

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
            h2 h2Var = (h2) list.get(size);
            if (G(h2Var, h3Var) && h2Var.f289745a == null && h2Var.f289746b == null) {
                list.remove(h2Var);
            }
        }
    }

    public final boolean G(h2 h2Var, h3 h3Var) {
        if (h2Var.f289746b == h3Var) {
            h2Var.f289746b = null;
        } else {
            if (h2Var.f289745a != h3Var) {
                return false;
            }
            h2Var.f289745a = null;
        }
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        h3Var.itemView.setTranslationX(0.0f);
        h3Var.itemView.setTranslationY(0.0f);
        h(h3Var);
        return true;
    }

    public final void H(h3 h3Var) {
        if (f289787u == null) {
            f289787u = new ValueAnimator().getInterpolator();
        }
        h3Var.itemView.animate().setInterpolator(f289787u);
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
        ArrayList arrayList = this.f289790j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((j2) arrayList.get(size)).f289776a == h3Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                x(h3Var);
                arrayList.remove(size);
            }
        }
        F(this.f289791k, h3Var);
        float f16 = 1.0f;
        if (this.f289788h.remove(h3Var)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setTranslationX(0.0f);
            y(h3Var);
        }
        if (this.f289789i.remove(h3Var)) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
        }
        ArrayList arrayList4 = this.f289794n;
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
        ArrayList arrayList6 = this.f289793m;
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
                if (((j2) arrayList7.get(size4)).f289776a == h3Var) {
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
        ArrayList arrayList8 = this.f289792l;
        int size5 = arrayList8.size() - 1;
        while (size5 >= 0) {
            ArrayList arrayList9 = (ArrayList) arrayList8.get(size5);
            if (arrayList9.remove(h3Var)) {
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList10.add(Float.valueOf(f16));
                Collections.reverse(arrayList10);
                ie0.a.d(view, arrayList10.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                h(h3Var);
                if (arrayList9.isEmpty()) {
                    arrayList8.remove(size5);
                }
            }
            size5--;
            f16 = 1.0f;
        }
        this.f289797q.remove(h3Var);
        this.f289795o.remove(h3Var);
        this.f289798r.remove(h3Var);
        this.f289796p.remove(h3Var);
        E();
    }

    @Override // androidx.recyclerview.widget.k2
    public void k() {
        float f16;
        ArrayList arrayList = this.f289790j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j2 j2Var = (j2) arrayList.get(size);
            View view = j2Var.f289776a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            x(j2Var.f289776a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f289788h;
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            y((h3) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f289789i;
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
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
            arrayList3.remove(size3);
            size3--;
        }
        ArrayList arrayList5 = this.f289791k;
        int size4 = arrayList5.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            h2 h2Var = (h2) arrayList5.get(size4);
            h3 h3Var2 = h2Var.f289745a;
            if (h3Var2 != null) {
                G(h2Var, h3Var2);
            }
            h3 h3Var3 = h2Var.f289746b;
            if (h3Var3 != null) {
                G(h2Var, h3Var3);
            }
        }
        arrayList5.clear();
        if (!o()) {
            return;
        }
        ArrayList arrayList6 = this.f289793m;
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
                    j2 j2Var2 = (j2) arrayList7.get(size6);
                    View view3 = j2Var2.f289776a.itemView;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    x(j2Var2.f289776a);
                    arrayList7.remove(size6);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(arrayList7);
                    }
                }
            }
        }
        ArrayList arrayList8 = this.f289792l;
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
                ie0.a.d(view4, arrayList10.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view4.setAlpha(((Float) arrayList10.get(0)).floatValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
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
        ArrayList arrayList11 = this.f289794n;
        int size9 = arrayList11.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                D(this.f289797q);
                D(this.f289796p);
                D(this.f289795o);
                D(this.f289798r);
                i();
                return;
            }
            ArrayList arrayList12 = (ArrayList) arrayList11.get(size9);
            int size10 = arrayList12.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    h2 h2Var2 = (h2) arrayList12.get(size10);
                    h3 h3Var5 = h2Var2.f289745a;
                    if (h3Var5 != null) {
                        G(h2Var2, h3Var5);
                    }
                    h3 h3Var6 = h2Var2.f289746b;
                    if (h3Var6 != null) {
                        G(h2Var2, h3Var6);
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
        return (this.f289789i.isEmpty() && this.f289791k.isEmpty() && this.f289790j.isEmpty() && this.f289788h.isEmpty() && this.f289796p.isEmpty() && this.f289797q.isEmpty() && this.f289795o.isEmpty() && this.f289798r.isEmpty() && this.f289793m.isEmpty() && this.f289792l.isEmpty() && this.f289794n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.k2
    public void s() {
        ArrayList arrayList = this.f289788h;
        boolean z16 = !arrayList.isEmpty();
        ArrayList arrayList2 = this.f289790j;
        boolean z17 = !arrayList2.isEmpty();
        ArrayList arrayList3 = this.f289791k;
        boolean z18 = !arrayList3.isEmpty();
        ArrayList arrayList4 = this.f289789i;
        boolean z19 = !arrayList4.isEmpty();
        if (z16 || z17 || z19 || z18) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h3 h3Var = (h3) it.next();
                View view = h3Var.itemView;
                this.f289797q.add(h3Var);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                c2 c2Var = new c2(this, h3Var, viewPropertyAnimatorAnimate, view);
                i2 i2Var = this.f289799s;
                if (i2Var == null || !((v1) i2Var).a(h3Var, c2Var)) {
                    viewPropertyAnimatorAnimate.setDuration(this.f7810d).alpha(0.0f).setListener(c2Var).start();
                }
            }
            arrayList.clear();
            if (z17) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.f289793m.add(arrayList5);
                arrayList2.clear();
                z1 z1Var = new z1(this, arrayList5);
                if (z16) {
                    View view2 = ((j2) arrayList5.get(0)).f289776a.itemView;
                    long j16 = this.f7810d;
                    WeakHashMap weakHashMap = o1.f235921a;
                    g4.x0.n(view2, z1Var, j16);
                } else {
                    z1Var.run();
                }
            }
            if (z18) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.f289794n.add(arrayList6);
                arrayList3.clear();
                a2 a2Var = new a2(this, arrayList6);
                if (z16) {
                    View view3 = ((h2) arrayList6.get(0)).f289745a.itemView;
                    long j17 = this.f7810d;
                    WeakHashMap weakHashMap2 = o1.f235921a;
                    g4.x0.n(view3, a2Var, j17);
                } else {
                    a2Var.run();
                }
            }
            if (z19) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.f289792l.add(arrayList7);
                arrayList4.clear();
                b2 b2Var = new b2(this, arrayList7);
                if (!z16 && !z17 && !z18) {
                    b2Var.run();
                    return;
                }
                long jMax = (z16 ? this.f7810d : 0L) + Math.max(z17 ? this.f7811e : 0L, z18 ? this.f7812f : 0L);
                View view4 = ((h3) arrayList7.get(0)).itemView;
                WeakHashMap weakHashMap3 = o1.f235921a;
                g4.x0.n(view4, b2Var, jMax);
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
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f289789i.add(h3Var);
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
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (h3Var2 != null) {
            H(h3Var2);
            h3Var2.itemView.setTranslationX(-i26);
            h3Var2.itemView.setTranslationY(-i27);
            View view2 = h3Var2.itemView;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ball/view/FloatMenuViewItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        this.f289791k.add(new h2(h3Var, h3Var2, i16, i17, i18, i19));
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
        this.f289790j.add(new j2(h3Var, translationX, translationY, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean w(h3 h3Var) {
        H(h3Var);
        this.f289788h.add(h3Var);
        return true;
    }
}
