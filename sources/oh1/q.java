package oh1;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.j2;
import androidx.recyclerview.widget.l3;
import g4.o1;
import g4.x0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class q extends l3 {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f319570s;

    /* renamed from: t, reason: collision with root package name */
    public static final Method f319571t;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f319572h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f319573i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f319574j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f319575k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f319576l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f319577m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f319578n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f319579o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f319580p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f319581q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f319582r = new ArrayList();

    static {
        Method declaredMethod = h3.class.getDeclaredMethod("shouldIgnore", new Class[0]);
        declaredMethod.setAccessible(true);
        f319571t = declaredMethod;
    }

    public final void D(List viewHolders) {
        kotlin.jvm.internal.o.g(viewHolders, "viewHolders");
        int size = viewHolders.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i16 = size - 1;
            Object obj = viewHolders.get(size);
            kotlin.jvm.internal.o.d(obj);
            ((h3) obj).itemView.animate().cancel();
            if (i16 < 0) {
                return;
            } else {
                size = i16;
            }
        }
    }

    public final void E() {
        if (o()) {
            return;
        }
        i();
    }

    public final void F(List list, h3 h3Var) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i16 = size - 1;
            c cVar = (c) list.get(size);
            if (G(cVar, h3Var) && cVar.f319524a == null && cVar.f319525b == null) {
                list.remove(cVar);
            }
            if (i16 < 0) {
                return;
            } else {
                size = i16;
            }
        }
    }

    public final boolean G(c cVar, h3 h3Var) {
        if (cVar.f319525b == h3Var) {
            cVar.f319525b = null;
        } else {
            if (cVar.f319524a != h3Var) {
                return false;
            }
            cVar.f319524a = null;
        }
        kotlin.jvm.internal.o.d(h3Var);
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        h3Var.itemView.setTranslationX(0.0f);
        h3Var.itemView.setTranslationY(0.0f);
        h(h3Var);
        return true;
    }

    public final void H(h3 h3Var) {
        if (f319570s == null) {
            f319570s = new ValueAnimator().getInterpolator();
        }
        h3Var.itemView.animate().setInterpolator(f319570s);
        j(h3Var);
    }

    @Override // androidx.recyclerview.widget.l3, androidx.recyclerview.widget.k2
    public boolean b(h3 oldHolder, h3 newHolder, j2 preInfo, j2 postInfo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(oldHolder, "oldHolder");
        kotlin.jvm.internal.o.g(newHolder, "newHolder");
        kotlin.jvm.internal.o.g(preInfo, "preInfo");
        kotlin.jvm.internal.o.g(postInfo, "postInfo");
        int i18 = preInfo.f7793a;
        int i19 = preInfo.f7794b;
        Object objInvoke = f319571t.invoke(newHolder, new Object[0]);
        kotlin.jvm.internal.o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objInvoke).booleanValue()) {
            i16 = preInfo.f7793a;
            i17 = preInfo.f7794b;
        } else {
            i16 = postInfo.f7793a;
            i17 = postInfo.f7794b;
        }
        int i26 = i16;
        int i27 = i17;
        int i28 = preInfo.f7795c - preInfo.f7794b;
        int i29 = postInfo.f7795c - postInfo.f7794b;
        float translationX = oldHolder.itemView.getTranslationX();
        float translationY = oldHolder.itemView.getTranslationY();
        int i36 = (int) ((i26 - i18) - translationX);
        int i37 = (int) ((i27 - i19) - translationY);
        if (kotlin.jvm.internal.o.b(oldHolder, newHolder)) {
            return v(oldHolder, i18, i19, i26, i27);
        }
        oh5.l lVar = i28 == i29 ? null : new oh5.l(Integer.valueOf(i28), Integer.valueOf(i29));
        H(oldHolder);
        oldHolder.itemView.setTranslationX(translationX);
        oldHolder.itemView.setTranslationY(translationY);
        H(newHolder);
        View view = newHolder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemHolderInfo;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        newHolder.itemView.setTranslationX(-i36);
        newHolder.itemView.setTranslationY(-i37);
        this.f319575k.add(new c(oldHolder, newHolder, i18, i19, i26, i27, lVar));
        return true;
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean g(h3 viewHolder, List payloads) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        return !payloads.isEmpty() || f(viewHolder);
    }

    @Override // androidx.recyclerview.widget.k2
    public void j(h3 item) {
        kotlin.jvm.internal.o.g(item, "item");
        View itemView = item.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        itemView.animate().cancel();
        ArrayList arrayList = this.f319574j;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i16 = size - 1;
                Object obj = arrayList.get(size);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                if (((d) obj).f319531a == item) {
                    itemView.setTranslationY(0.0f);
                    itemView.setTranslationX(0.0f);
                    x(item);
                    arrayList.remove(size);
                }
                if (i16 < 0) {
                    break;
                } else {
                    size = i16;
                }
            }
        }
        F(this.f319575k, item);
        float f16 = 1.0f;
        if (this.f319572h.remove(item)) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(itemView, arrayList2.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            itemView.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(itemView, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            y(item);
        }
        if (this.f319573i.remove(item)) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(itemView, arrayList3.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            itemView.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(itemView, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(item);
        }
        ArrayList arrayList4 = this.f319578n;
        int size2 = arrayList4.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i17 = size2 - 1;
                Object obj2 = arrayList4.get(size2);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                ArrayList arrayList5 = (ArrayList) obj2;
                F(arrayList5, item);
                if (arrayList5.isEmpty()) {
                    arrayList4.remove(size2);
                }
                if (i17 < 0) {
                    break;
                } else {
                    size2 = i17;
                }
            }
        }
        ArrayList arrayList6 = this.f319577m;
        int size3 = arrayList6.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i18 = size3 - 1;
                Object obj3 = arrayList6.get(size3);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                ArrayList arrayList7 = (ArrayList) obj3;
                int size4 = arrayList7.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i19 = size4 - 1;
                        Object obj4 = arrayList7.get(size4);
                        kotlin.jvm.internal.o.f(obj4, "get(...)");
                        if (((d) obj4).f319531a == item) {
                            itemView.setTranslationY(0.0f);
                            itemView.setTranslationX(0.0f);
                            x(item);
                            arrayList7.remove(size4);
                            if (arrayList7.isEmpty()) {
                                arrayList6.remove(size3);
                            }
                        } else if (i19 < 0) {
                            break;
                        } else {
                            size4 = i19;
                        }
                    }
                }
                if (i18 < 0) {
                    break;
                } else {
                    size3 = i18;
                }
            }
        }
        ArrayList arrayList8 = this.f319576l;
        int size5 = arrayList8.size() - 1;
        if (size5 >= 0) {
            int i26 = size5;
            while (true) {
                int i27 = i26 - 1;
                Object obj5 = arrayList8.get(i26);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                ArrayList arrayList9 = (ArrayList) obj5;
                if (arrayList9.remove(item)) {
                    ArrayList arrayList10 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList10.add(Float.valueOf(f16));
                    Collections.reverse(arrayList10);
                    ie0.a.d(itemView, arrayList10.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    itemView.setAlpha(((Float) arrayList10.get(0)).floatValue());
                    ie0.a.f(itemView, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimation", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    h(item);
                    if (arrayList9.isEmpty()) {
                        arrayList8.remove(i26);
                    }
                }
                if (i27 < 0) {
                    break;
                }
                i26 = i27;
                f16 = 1.0f;
            }
        }
        this.f319581q.remove(item);
        this.f319579o.remove(item);
        this.f319582r.remove(item);
        this.f319580p.remove(item);
        E();
    }

    @Override // androidx.recyclerview.widget.k2
    public void k() {
        float f16;
        ArrayList arrayList = this.f319574j;
        int i16 = -1;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            Object obj = arrayList.get(size);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            d dVar = (d) obj;
            View itemView = dVar.f319531a.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            itemView.setTranslationY(0.0f);
            itemView.setTranslationX(0.0f);
            x(dVar.f319531a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.f319572h;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            Object obj2 = arrayList2.get(size2);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            y((h3) obj2);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f319573i;
        int size3 = arrayList3.size() - 1;
        while (true) {
            f16 = 1.0f;
            if (-1 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(size3);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            h3 h3Var = (h3) obj3;
            View view = h3Var.itemView;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList4.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h(h3Var);
            arrayList3.remove(size3);
            size3--;
        }
        ArrayList arrayList5 = this.f319575k;
        for (int size4 = arrayList5.size() - 1; -1 < size4; size4--) {
            Object obj4 = arrayList5.get(size4);
            kotlin.jvm.internal.o.f(obj4, "get(...)");
            c cVar = (c) obj4;
            h3 h3Var2 = cVar.f319524a;
            if (h3Var2 != null) {
                G(cVar, h3Var2);
            }
            h3 h3Var3 = cVar.f319525b;
            if (h3Var3 != null) {
                G(cVar, h3Var3);
            }
        }
        arrayList5.clear();
        if (o()) {
            ArrayList arrayList6 = this.f319577m;
            for (int size5 = arrayList6.size() - 1; -1 < size5; size5--) {
                Object obj5 = arrayList6.get(size5);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                ArrayList arrayList7 = (ArrayList) obj5;
                for (int size6 = arrayList7.size() - 1; -1 < size6; size6--) {
                    Object obj6 = arrayList7.get(size6);
                    kotlin.jvm.internal.o.f(obj6, "get(...)");
                    d dVar2 = (d) obj6;
                    View itemView2 = dVar2.f319531a.itemView;
                    kotlin.jvm.internal.o.f(itemView2, "itemView");
                    itemView2.setTranslationY(0.0f);
                    itemView2.setTranslationX(0.0f);
                    x(dVar2.f319531a);
                    arrayList7.remove(size6);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(arrayList7);
                    }
                }
            }
            ArrayList arrayList8 = this.f319576l;
            int size7 = arrayList8.size() - 1;
            while (i16 < size7) {
                Object obj7 = arrayList8.get(size7);
                kotlin.jvm.internal.o.f(obj7, "get(...)");
                ArrayList arrayList9 = (ArrayList) obj7;
                int size8 = arrayList9.size() + i16;
                while (i16 < size8) {
                    Object obj8 = arrayList9.get(size8);
                    kotlin.jvm.internal.o.f(obj8, "get(...)");
                    h3 h3Var4 = (h3) obj8;
                    View itemView3 = h3Var4.itemView;
                    kotlin.jvm.internal.o.f(itemView3, "itemView");
                    ArrayList arrayList10 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList10.add(Float.valueOf(f16));
                    Collections.reverse(arrayList10);
                    ie0.a.d(itemView3, arrayList10.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    itemView3.setAlpha(((Float) arrayList10.get(0)).floatValue());
                    ie0.a.f(itemView3, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    h(h3Var4);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList8.remove(arrayList9);
                    }
                    size8--;
                    i16 = -1;
                    f16 = 1.0f;
                }
                size7--;
                i16 = -1;
                f16 = 1.0f;
            }
            ArrayList arrayList11 = this.f319578n;
            for (int size9 = arrayList11.size() - 1; -1 < size9; size9--) {
                Object obj9 = arrayList11.get(size9);
                kotlin.jvm.internal.o.f(obj9, "get(...)");
                ArrayList arrayList12 = (ArrayList) obj9;
                for (int size10 = arrayList12.size() - 1; -1 < size10; size10--) {
                    Object obj10 = arrayList12.get(size10);
                    kotlin.jvm.internal.o.f(obj10, "get(...)");
                    c cVar2 = (c) obj10;
                    h3 h3Var5 = cVar2.f319524a;
                    if (h3Var5 != null) {
                        G(cVar2, h3Var5);
                    }
                    h3 h3Var6 = cVar2.f319525b;
                    if (h3Var6 != null) {
                        G(cVar2, h3Var6);
                    }
                    if (arrayList12.isEmpty()) {
                        arrayList11.remove(arrayList12);
                    }
                }
            }
            D(this.f319581q);
            D(this.f319580p);
            D(this.f319579o);
            D(this.f319582r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean o() {
        return (this.f319573i.isEmpty() && this.f319575k.isEmpty() && this.f319574j.isEmpty() && this.f319572h.isEmpty() && this.f319580p.isEmpty() && this.f319581q.isEmpty() && this.f319579o.isEmpty() && this.f319582r.isEmpty() && this.f319577m.isEmpty() && this.f319576l.isEmpty() && this.f319578n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.k2
    public void s() {
        ArrayList arrayList = this.f319572h;
        boolean z16 = !arrayList.isEmpty();
        ArrayList arrayList2 = this.f319574j;
        boolean z17 = !arrayList2.isEmpty();
        ArrayList arrayList3 = this.f319575k;
        boolean z18 = !arrayList3.isEmpty();
        ArrayList arrayList4 = this.f319573i;
        boolean z19 = !arrayList4.isEmpty();
        if (z16 || z17 || z19 || z18) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                h3 h3Var = (h3) next;
                View itemView = h3Var.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                ViewPropertyAnimator viewPropertyAnimatorAnimate = itemView.animate();
                this.f319581q.add(h3Var);
                viewPropertyAnimatorAnimate.setDuration(this.f7810d).alpha(0.0f).setListener(new m(this, h3Var, viewPropertyAnimatorAnimate, itemView)).start();
            }
            arrayList.clear();
            if (z17) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.addAll(arrayList2);
                this.f319577m.add(arrayList5);
                arrayList2.clear();
                p pVar = new p(arrayList5, this);
                if (z16) {
                    View itemView2 = ((d) arrayList5.get(0)).f319531a.itemView;
                    kotlin.jvm.internal.o.f(itemView2, "itemView");
                    long j16 = this.f7810d;
                    WeakHashMap weakHashMap = o1.f235921a;
                    x0.n(itemView2, pVar, j16);
                } else {
                    pVar.run();
                }
            }
            if (z18) {
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(arrayList3);
                this.f319578n.add(arrayList6);
                arrayList3.clear();
                o oVar = new o(arrayList6, this);
                if (z16) {
                    h3 h3Var2 = ((c) arrayList6.get(0)).f319524a;
                    kotlin.jvm.internal.o.d(h3Var2);
                    View view = h3Var2.itemView;
                    long j17 = this.f7810d;
                    WeakHashMap weakHashMap2 = o1.f235921a;
                    x0.n(view, oVar, j17);
                } else {
                    oVar.run();
                }
            }
            if (z19) {
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList4);
                this.f319576l.add(arrayList7);
                arrayList4.clear();
                n nVar = new n(arrayList7, this);
                if (!z16 && !z17 && !z18) {
                    nVar.run();
                    return;
                }
                long jMax = (long) ((z16 ? this.f7810d : 0L) + Math.max(z17 ? this.f7811e : 0L, z18 ? this.f7812f : 0L));
                View itemView3 = ((h3) arrayList7.get(0)).itemView;
                kotlin.jvm.internal.o.f(itemView3, "itemView");
                WeakHashMap weakHashMap3 = o1.f235921a;
                x0.n(itemView3, nVar, jMax);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean t(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        H(holder);
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/backup/roambackup/ui/anim/ExpandableRvAnimator", "animateAdd", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f319573i.add(holder);
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean u(h3 oldHolder, h3 newHolder, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(oldHolder, "oldHolder");
        kotlin.jvm.internal.o.g(newHolder, "newHolder");
        throw new IllegalAccessError();
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean v(h3 holder, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        int translationX = i16 + ((int) holder.itemView.getTranslationX());
        int translationY = i17 + ((int) holder.itemView.getTranslationY());
        H(holder);
        int i26 = i18 - translationX;
        int i27 = i19 - translationY;
        if (i26 == 0 && i27 == 0) {
            x(holder);
            return false;
        }
        if (i26 != 0) {
            itemView.setTranslationX(-i26);
        }
        if (i27 != 0) {
            itemView.setTranslationY(-i27);
        }
        this.f319574j.add(new d(holder, translationX, translationY, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean w(h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        H(holder);
        this.f319572h.add(holder);
        return true;
    }
}
