package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class l extends androidx.recyclerview.widget.l3 {

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f130798h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f130799i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f130800j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f130801k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f130802l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f130803m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f130804n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f130805o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f130806p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f130807q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f130808r = new ArrayList();

    public l() {
        new DecelerateInterpolator();
        this.f7827g = false;
    }

    public final void D(List list) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i16 = size - 1;
            ((androidx.recyclerview.widget.h3) list.get(size)).itemView.animate().cancel();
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

    public final void F(List list, androidx.recyclerview.widget.h3 h3Var) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i16 = size - 1;
            b bVar = (b) list.get(size);
            if (G(bVar, h3Var) && bVar.f130621a == null && bVar.f130622b == null) {
                list.remove(bVar);
            }
            if (i16 < 0) {
                return;
            } else {
                size = i16;
            }
        }
    }

    public final boolean G(b bVar, androidx.recyclerview.widget.h3 h3Var) {
        if (bVar.f130622b == h3Var) {
            bVar.f130622b = null;
        } else {
            if (bVar.f130621a != h3Var) {
                return false;
            }
            bVar.f130621a = null;
        }
        kotlin.jvm.internal.o.d(h3Var);
        View view = h3Var.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "endChangeAnimationIfNecessary", "(Lcom/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator$ChangeInfo;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        h3Var.itemView.setTranslationX(0.0f);
        h3Var.itemView.setTranslationY(0.0f);
        h(h3Var);
        return true;
    }

    @Override // androidx.recyclerview.widget.k2
    public void j(androidx.recyclerview.widget.h3 item) {
        kotlin.jvm.internal.o.g(item, "item");
        View itemView = item.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        itemView.animate().cancel();
        ArrayList arrayList = this.f130800j;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i16 = size - 1;
                Object obj = arrayList.get(size);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                if (((e) obj).f130666a == item) {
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
        F(this.f130801k, item);
        if (this.f130798h.remove(item)) {
            View itemView2 = item.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            m.a(itemView2);
            y(item);
        }
        if (this.f130799i.remove(item)) {
            View itemView3 = item.itemView;
            kotlin.jvm.internal.o.f(itemView3, "itemView");
            m.a(itemView3);
            h(item);
        }
        ArrayList arrayList2 = this.f130804n;
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i17 = size2 - 1;
                Object obj2 = arrayList2.get(size2);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                ArrayList arrayList3 = (ArrayList) obj2;
                F(arrayList3, item);
                if (arrayList3.isEmpty()) {
                    arrayList2.remove(size2);
                }
                if (i17 < 0) {
                    break;
                } else {
                    size2 = i17;
                }
            }
        }
        ArrayList arrayList4 = this.f130803m;
        int size3 = arrayList4.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i18 = size3 - 1;
                Object obj3 = arrayList4.get(size3);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                ArrayList arrayList5 = (ArrayList) obj3;
                int size4 = arrayList5.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i19 = size4 - 1;
                        Object obj4 = arrayList5.get(size4);
                        kotlin.jvm.internal.o.f(obj4, "get(...)");
                        if (((e) obj4).f130666a == item) {
                            itemView.setTranslationY(0.0f);
                            itemView.setTranslationX(0.0f);
                            x(item);
                            arrayList5.remove(size4);
                            if (arrayList5.isEmpty()) {
                                arrayList4.remove(size3);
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
        ArrayList arrayList6 = this.f130802l;
        int size5 = arrayList6.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i26 = size5 - 1;
                Object obj5 = arrayList6.get(size5);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                ArrayList arrayList7 = (ArrayList) obj5;
                if (arrayList7.remove(item)) {
                    View itemView4 = item.itemView;
                    kotlin.jvm.internal.o.f(itemView4, "itemView");
                    m.a(itemView4);
                    h(item);
                    if (arrayList7.isEmpty()) {
                        arrayList6.remove(size5);
                    }
                }
                if (i26 < 0) {
                    break;
                } else {
                    size5 = i26;
                }
            }
        }
        this.f130807q.remove(item);
        this.f130805o.remove(item);
        this.f130808r.remove(item);
        this.f130806p.remove(item);
        E();
    }

    @Override // androidx.recyclerview.widget.k2
    public void k() {
        String str;
        ArrayList arrayList = this.f130800j;
        int i16 = -1;
        int size = arrayList.size() - 1;
        while (true) {
            str = "itemView";
            if (-1 >= size) {
                break;
            }
            Object obj = arrayList.get(size);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            e eVar = (e) obj;
            View itemView = eVar.f130666a.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            itemView.setTranslationY(0.0f);
            itemView.setTranslationX(0.0f);
            x(eVar.f130666a);
            arrayList.remove(size);
            size--;
        }
        ArrayList arrayList2 = this.f130798h;
        for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
            Object obj2 = arrayList2.get(size2);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            y((androidx.recyclerview.widget.h3) obj2);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f130799i;
        for (int size3 = arrayList3.size() - 1; -1 < size3; size3--) {
            Object obj3 = arrayList3.get(size3);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) obj3;
            View itemView2 = h3Var.itemView;
            kotlin.jvm.internal.o.f(itemView2, "itemView");
            m.a(itemView2);
            h(h3Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f130801k;
        for (int size4 = arrayList4.size() - 1; -1 < size4; size4--) {
            Object obj4 = arrayList4.get(size4);
            kotlin.jvm.internal.o.f(obj4, "get(...)");
            b bVar = (b) obj4;
            androidx.recyclerview.widget.h3 h3Var2 = bVar.f130621a;
            if (h3Var2 != null) {
                G(bVar, h3Var2);
            }
            androidx.recyclerview.widget.h3 h3Var3 = bVar.f130622b;
            if (h3Var3 != null) {
                G(bVar, h3Var3);
            }
        }
        arrayList4.clear();
        if (o()) {
            ArrayList arrayList5 = this.f130803m;
            for (int size5 = arrayList5.size() - 1; -1 < size5; size5--) {
                Object obj5 = arrayList5.get(size5);
                kotlin.jvm.internal.o.f(obj5, "get(...)");
                ArrayList arrayList6 = (ArrayList) obj5;
                for (int size6 = arrayList6.size() - 1; -1 < size6; size6--) {
                    Object obj6 = arrayList6.get(size6);
                    kotlin.jvm.internal.o.f(obj6, "get(...)");
                    e eVar2 = (e) obj6;
                    View itemView3 = eVar2.f130666a.itemView;
                    kotlin.jvm.internal.o.f(itemView3, "itemView");
                    itemView3.setTranslationY(0.0f);
                    itemView3.setTranslationX(0.0f);
                    x(eVar2.f130666a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f130802l;
            int size7 = arrayList7.size() - 1;
            while (i16 < size7) {
                Object obj7 = arrayList7.get(size7);
                kotlin.jvm.internal.o.f(obj7, "get(...)");
                ArrayList arrayList8 = (ArrayList) obj7;
                int size8 = arrayList8.size() + i16;
                while (i16 < size8) {
                    Object obj8 = arrayList8.get(size8);
                    kotlin.jvm.internal.o.f(obj8, "get(...)");
                    androidx.recyclerview.widget.h3 h3Var4 = (androidx.recyclerview.widget.h3) obj8;
                    View view = h3Var4.itemView;
                    kotlin.jvm.internal.o.f(view, str);
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList9.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList9);
                    String str2 = str;
                    ie0.a.d(view, arrayList9.toArray(), "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList9.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "endAnimations", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    h(h3Var4);
                    if (size8 < arrayList8.size()) {
                        arrayList8.remove(size8);
                    }
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                    size8--;
                    str = str2;
                    i16 = -1;
                }
                size7--;
                i16 = -1;
            }
            ArrayList arrayList10 = this.f130804n;
            for (int size9 = arrayList10.size() - 1; -1 < size9; size9--) {
                Object obj9 = arrayList10.get(size9);
                kotlin.jvm.internal.o.f(obj9, "get(...)");
                ArrayList arrayList11 = (ArrayList) obj9;
                for (int size10 = arrayList11.size() - 1; -1 < size10; size10--) {
                    Object obj10 = arrayList11.get(size10);
                    kotlin.jvm.internal.o.f(obj10, "get(...)");
                    b bVar2 = (b) obj10;
                    androidx.recyclerview.widget.h3 h3Var5 = bVar2.f130621a;
                    if (h3Var5 != null) {
                        G(bVar2, h3Var5);
                    }
                    androidx.recyclerview.widget.h3 h3Var6 = bVar2.f130622b;
                    if (h3Var6 != null) {
                        G(bVar2, h3Var6);
                    }
                    if (arrayList11.isEmpty()) {
                        arrayList10.remove(arrayList11);
                    }
                }
            }
            D(this.f130807q);
            D(this.f130806p);
            D(this.f130805o);
            D(this.f130808r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.k2
    public boolean o() {
        return (this.f130799i.isEmpty() ^ true) || (this.f130801k.isEmpty() ^ true) || (this.f130800j.isEmpty() ^ true) || (this.f130798h.isEmpty() ^ true) || (this.f130806p.isEmpty() ^ true) || (this.f130807q.isEmpty() ^ true) || (this.f130805o.isEmpty() ^ true) || (this.f130808r.isEmpty() ^ true) || (this.f130803m.isEmpty() ^ true) || (this.f130802l.isEmpty() ^ true) || (this.f130804n.isEmpty() ^ true);
    }

    @Override // androidx.recyclerview.widget.k2
    public void s() {
        ArrayList arrayList = this.f130798h;
        boolean z16 = !arrayList.isEmpty();
        ArrayList arrayList2 = this.f130800j;
        boolean z17 = !arrayList2.isEmpty();
        ArrayList arrayList3 = this.f130801k;
        boolean z18 = !arrayList3.isEmpty();
        ArrayList arrayList4 = this.f130799i;
        boolean z19 = !arrayList4.isEmpty();
        if (z16 || z17 || z19 || z18) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
                kotlin.jvm.internal.o.d(h3Var);
                o1 o1Var = (o1) this;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = h3Var.itemView.animate();
                viewPropertyAnimatorAnimate.translationY((-h3Var.itemView.getHeight()) * 0.25f);
                viewPropertyAnimatorAnimate.alpha(0.0f);
                viewPropertyAnimatorAnimate.setDuration(o1Var.f7809c);
                viewPropertyAnimatorAnimate.setInterpolator(viewPropertyAnimatorAnimate.getInterpolator());
                viewPropertyAnimatorAnimate.setListener(new d(o1Var, h3Var));
                viewPropertyAnimatorAnimate.setStartDelay(Math.abs((h3Var.getOldPosition() * o1Var.f7810d) / 4));
                viewPropertyAnimatorAnimate.start();
                this.f130807q.add(h3Var);
                arrayList4 = arrayList4;
                z19 = z19;
            }
            ArrayList arrayList5 = arrayList4;
            boolean z26 = z19;
            arrayList.clear();
            if (z17) {
                ArrayList arrayList6 = new ArrayList(arrayList2);
                this.f130803m.add(arrayList6);
                arrayList2.clear();
                k kVar = new k(this, arrayList6);
                if (z16) {
                    View itemView = ((e) arrayList6.get(0)).f130666a.itemView;
                    kotlin.jvm.internal.o.f(itemView, "itemView");
                    itemView.postOnAnimationDelayed(kVar, this.f7810d);
                } else {
                    kVar.run();
                }
            }
            if (z18) {
                ArrayList arrayList7 = new ArrayList(arrayList3);
                this.f130804n.add(arrayList7);
                arrayList3.clear();
                j jVar = new j(this, arrayList7);
                if (z16) {
                    androidx.recyclerview.widget.h3 h3Var2 = ((b) arrayList7.get(0)).f130621a;
                    kotlin.jvm.internal.o.d(h3Var2);
                    h3Var2.itemView.postOnAnimationDelayed(jVar, this.f7810d);
                } else {
                    jVar.run();
                }
            }
            if (z26) {
                ArrayList arrayList8 = new ArrayList(arrayList5);
                this.f130802l.add(arrayList8);
                arrayList5.clear();
                i iVar = new i(this, arrayList8);
                if (!z16 && !z17 && !z18) {
                    iVar.run();
                    return;
                }
                long j16 = z16 ? this.f7810d : 0L;
                long j17 = z17 ? this.f7811e : 0L;
                long j18 = z18 ? this.f7812f : 0L;
                if (j17 < j18) {
                    j17 = j18;
                }
                View itemView2 = ((androidx.recyclerview.widget.h3) arrayList8.get(0)).itemView;
                kotlin.jvm.internal.o.f(itemView2, "itemView");
                itemView2.postOnAnimationDelayed(iVar, j16 + j17);
            }
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean t(androidx.recyclerview.widget.h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        j(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        m.a(itemView);
        holder.itemView.setTranslationY((-r0.getHeight()) * 0.25f);
        View view = holder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/FadeInDownAnimator", "preAnimateAddImpl", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/FadeInDownAnimator", "preAnimateAddImpl", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f130799i.add(holder);
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean u(androidx.recyclerview.widget.h3 oldHolder, androidx.recyclerview.widget.h3 newHolder, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(oldHolder, "oldHolder");
        kotlin.jvm.internal.o.g(newHolder, "newHolder");
        if (oldHolder == newHolder) {
            return v(oldHolder, i16, i17, i18, i19);
        }
        float translationX = oldHolder.itemView.getTranslationX();
        float translationY = oldHolder.itemView.getTranslationY();
        float alpha = oldHolder.itemView.getAlpha();
        j(oldHolder);
        int i26 = (int) ((i18 - i16) - translationX);
        int i27 = (int) ((i19 - i17) - translationY);
        oldHolder.itemView.setTranslationX(translationX);
        oldHolder.itemView.setTranslationY(translationY);
        View view = oldHolder.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(alpha));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        j(newHolder);
        newHolder.itemView.setTranslationX(-i26);
        newHolder.itemView.setTranslationY(-i27);
        View view2 = newHolder.itemView;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/game/chatroom/view/BaseItemAnimator", "animateChange", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;Landroidx/recyclerview/widget/RecyclerView$ViewHolder;IIII)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
        this.f130801k.add(new b(oldHolder, newHolder, i16, i17, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean v(androidx.recyclerview.widget.h3 holder, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        int translationX = i16 + ((int) holder.itemView.getTranslationX());
        int translationY = i17 + ((int) holder.itemView.getTranslationY());
        j(holder);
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
        this.f130800j.add(new e(holder, translationX, translationY, i18, i19));
        return true;
    }

    @Override // androidx.recyclerview.widget.l3
    public boolean w(androidx.recyclerview.widget.h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        j(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        m.a(itemView);
        this.f130798h.add(holder);
        return true;
    }
}
