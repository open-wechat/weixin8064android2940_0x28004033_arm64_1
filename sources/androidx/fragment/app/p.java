package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class p extends n3 {
    @Override // androidx.fragment.app.n3
    public void b(List list, boolean z16) {
        l3 l3Var;
        ArrayList arrayList;
        HashMap map;
        ArrayList arrayList2;
        l3 l3Var2;
        boolean z17;
        Iterator it;
        boolean z18;
        Object obj;
        l3 l3Var3;
        View view;
        l3 l3Var4;
        View view2;
        Object objL;
        m3 m3Var;
        t0.b bVar;
        ArrayList arrayList3;
        l3 l3Var5;
        m3 m3Var2;
        ArrayList arrayList4;
        HashMap map2;
        ArrayList arrayList5;
        Rect rect;
        ArrayList arrayList6;
        b3 b3Var;
        View view3;
        Object obj2;
        Object obj3;
        View view4;
        Iterator it5;
        ArrayList arrayList7;
        boolean z19 = z16;
        Iterator it6 = list.iterator();
        m3 m3Var3 = null;
        m3 m3Var4 = null;
        while (true) {
            boolean zHasNext = it6.hasNext();
            l3Var = l3.VISIBLE;
            if (!zHasNext) {
                break;
            }
            m3 m3Var5 = (m3) it6.next();
            l3 l3VarC = l3.c(m3Var5.f7077c.mView);
            int iOrdinal = m3Var5.f7075a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 || iOrdinal == 3) {
                    }
                } else if (l3VarC != l3Var) {
                    m3Var4 = m3Var5;
                }
            }
            if (l3VarC == l3Var && m3Var3 == null) {
                m3Var3 = m3Var5;
            }
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList(list);
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            m3 m3Var6 = (m3) it7.next();
            c4.h hVar = new c4.h();
            m3Var6.d();
            m3Var6.f7079e.add(hVar);
            arrayList8.add(new m(m3Var6, hVar, z19));
            c4.h hVar2 = new c4.h();
            m3Var6.d();
            m3Var6.f7079e.add(hVar2);
            arrayList9.add(new o(m3Var6, hVar2, z19, !z19 ? m3Var6 != m3Var4 : m3Var6 != m3Var3));
            ((ArrayList) m3Var6.f7078d).add(new c(this, arrayList10, m3Var6));
        }
        HashMap map3 = new HashMap();
        Iterator it8 = arrayList9.iterator();
        b3 b3Var2 = null;
        while (it8.hasNext()) {
            o oVar = (o) it8.next();
            if (oVar.b()) {
                it5 = it8;
                arrayList7 = arrayList10;
            } else {
                Object obj4 = oVar.f7100c;
                b3 b3VarC = oVar.c(obj4);
                Object obj5 = oVar.f7102e;
                b3 b3VarC2 = oVar.c(obj5);
                it5 = it8;
                arrayList7 = arrayList10;
                m3 m3Var7 = oVar.f7082a;
                if (b3VarC != null && b3VarC2 != null && b3VarC != b3VarC2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m3Var7.f7077c + " returned Transition " + obj4 + " which uses a different Transition  type than its shared element transition " + obj5);
                }
                if (b3VarC == null) {
                    b3VarC = b3VarC2;
                }
                if (b3Var2 == null) {
                    b3Var2 = b3VarC;
                } else if (b3VarC != null && b3Var2 != b3VarC) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + m3Var7.f7077c + " returned Transition " + obj4 + " which uses a different Transition  type than other Fragments.");
                }
            }
            it8 = it5;
            arrayList10 = arrayList7;
        }
        ArrayList arrayList11 = arrayList10;
        l3 l3Var6 = l3.GONE;
        ViewGroup viewGroup = this.f7095a;
        if (b3Var2 == null) {
            Iterator it9 = arrayList9.iterator();
            while (it9.hasNext()) {
                o oVar2 = (o) it9.next();
                map3.put(oVar2.f7082a, Boolean.FALSE);
                oVar2.a();
            }
            l3Var2 = l3Var6;
            arrayList = arrayList8;
            arrayList2 = arrayList11;
            z17 = false;
            map = map3;
        } else {
            View view5 = new View(viewGroup.getContext());
            Rect rect2 = new Rect();
            ArrayList arrayList12 = new ArrayList();
            ArrayList arrayList13 = new ArrayList();
            t0.b bVar2 = new t0.b();
            Iterator it10 = arrayList9.iterator();
            HashMap map4 = map3;
            Rect rect3 = rect2;
            m3 m3Var8 = m3Var3;
            m3 m3Var9 = m3Var4;
            arrayList = arrayList8;
            Object obj6 = null;
            View view6 = null;
            boolean z26 = false;
            while (it10.hasNext()) {
                l3 l3Var7 = l3Var;
                Object obj7 = ((o) it10.next()).f7102e;
                if (!(obj7 != null) || m3Var8 == null || m3Var9 == null) {
                    bVar = bVar2;
                    arrayList3 = arrayList12;
                    l3Var5 = l3Var6;
                    m3Var2 = m3Var4;
                    arrayList4 = arrayList9;
                    map2 = map4;
                    arrayList5 = arrayList11;
                    rect = rect3;
                    arrayList6 = arrayList13;
                    b3Var = b3Var2;
                    view3 = view5;
                } else {
                    Object objX = b3Var2.x(b3Var2.g(obj7));
                    Fragment fragment = m3Var9.f7077c;
                    ArrayList<String> sharedElementSourceNames = fragment.getSharedElementSourceNames();
                    Fragment fragment2 = m3Var8.f7077c;
                    b3 b3Var3 = b3Var2;
                    ArrayList<String> sharedElementSourceNames2 = fragment2.getSharedElementSourceNames();
                    l3Var5 = l3Var6;
                    ArrayList<String> sharedElementTargetNames = fragment2.getSharedElementTargetNames();
                    View view7 = view5;
                    arrayList4 = arrayList9;
                    int i16 = 0;
                    while (true) {
                        obj2 = objX;
                        if (i16 >= sharedElementTargetNames.size()) {
                            break;
                        }
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i16));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i16));
                        }
                        i16++;
                        objX = obj2;
                    }
                    ArrayList<String> sharedElementTargetNames2 = fragment.getSharedElementTargetNames();
                    if (z19) {
                        fragment2.getEnterTransitionCallback();
                        fragment.getExitTransitionCallback();
                    } else {
                        fragment2.getExitTransitionCallback();
                        fragment.getEnterTransitionCallback();
                    }
                    int size = sharedElementSourceNames.size();
                    for (int i17 = 0; i17 < size; i17++) {
                        bVar2.put(sharedElementSourceNames.get(i17), sharedElementTargetNames2.get(i17));
                    }
                    t0.b bVar3 = new t0.b();
                    k(bVar3, fragment2.mView);
                    t0.m.k(bVar3, sharedElementSourceNames);
                    t0.m.k(bVar2, bVar3.keySet());
                    t0.b bVar4 = new t0.b();
                    k(bVar4, fragment.mView);
                    t0.m.k(bVar4, sharedElementTargetNames2);
                    t0.m.k(bVar4, bVar2.values());
                    int[] iArr = r2.f7142a;
                    for (int i18 = bVar2.f360074f - 1; i18 >= 0; i18--) {
                        if (!bVar4.containsKey((String) bVar2.j(i18))) {
                            bVar2.i(i18);
                        }
                    }
                    l(bVar3, bVar2.keySet());
                    l(bVar4, bVar2.values());
                    if (bVar2.isEmpty()) {
                        arrayList12.clear();
                        arrayList13.clear();
                        bVar = bVar2;
                        arrayList3 = arrayList12;
                        m3Var8 = m3Var3;
                        m3Var9 = m3Var4;
                        m3Var2 = m3Var9;
                        map2 = map4;
                        arrayList5 = arrayList11;
                        rect = rect3;
                        b3Var = b3Var3;
                        obj6 = null;
                        arrayList6 = arrayList13;
                        view3 = view7;
                    } else {
                        r2.c(fragment, fragment2, z19, bVar3, true);
                        bVar = bVar2;
                        b3Var = b3Var3;
                        m3 m3Var10 = m3Var4;
                        m3 m3Var11 = m3Var4;
                        HashMap map5 = map4;
                        arrayList6 = arrayList13;
                        arrayList3 = arrayList12;
                        m3 m3Var12 = m3Var3;
                        arrayList5 = arrayList11;
                        Rect rect4 = rect3;
                        g4.p0.a(viewGroup, new i(this, m3Var10, m3Var3, z16, bVar4));
                        Iterator it11 = ((t0.l) bVar3.values()).iterator();
                        while (true) {
                            t0.h hVar3 = (t0.h) it11;
                            if (!hVar3.hasNext()) {
                                break;
                            } else {
                                j(arrayList3, (View) hVar3.next());
                            }
                        }
                        if (sharedElementSourceNames.isEmpty()) {
                            obj3 = obj2;
                        } else {
                            View view8 = (View) bVar3.getOrDefault((String) sharedElementSourceNames.get(0), null);
                            obj3 = obj2;
                            b3Var.s(obj3, view8);
                            view6 = view8;
                        }
                        Iterator it12 = ((t0.l) bVar4.values()).iterator();
                        while (true) {
                            t0.h hVar4 = (t0.h) it12;
                            if (!hVar4.hasNext()) {
                                break;
                            } else {
                                j(arrayList6, (View) hVar4.next());
                            }
                        }
                        if (sharedElementTargetNames2.isEmpty() || (view4 = (View) bVar4.getOrDefault((String) sharedElementTargetNames2.get(0), null)) == null) {
                            rect = rect4;
                            view3 = view7;
                        } else {
                            rect = rect4;
                            g4.p0.a(viewGroup, new j(this, b3Var, view4, rect));
                            view3 = view7;
                            z26 = true;
                        }
                        b3Var.v(obj3, view3, arrayList3);
                        b3Var.q(obj3, null, null, null, null, obj3, arrayList6);
                        Boolean bool = Boolean.TRUE;
                        map2 = map5;
                        m3Var3 = m3Var12;
                        map2.put(m3Var3, bool);
                        m3Var2 = m3Var11;
                        map2.put(m3Var2, bool);
                        obj6 = obj3;
                        m3Var8 = m3Var3;
                        m3Var9 = m3Var2;
                    }
                }
                view5 = view3;
                rect3 = rect;
                arrayList12 = arrayList3;
                map4 = map2;
                arrayList13 = arrayList6;
                m3Var4 = m3Var2;
                b3Var2 = b3Var;
                bVar2 = bVar;
                l3Var = l3Var7;
                l3Var6 = l3Var5;
                arrayList9 = arrayList4;
                arrayList11 = arrayList5;
                z19 = z16;
            }
            t0.b bVar5 = bVar2;
            ArrayList arrayList14 = arrayList12;
            l3 l3Var8 = l3Var6;
            l3 l3Var9 = l3Var;
            ArrayList arrayList15 = arrayList9;
            map = map4;
            arrayList2 = arrayList11;
            Rect rect5 = rect3;
            b3 b3Var4 = b3Var2;
            m3 m3Var13 = m3Var4;
            ArrayList arrayList16 = arrayList13;
            View view9 = view5;
            ArrayList arrayList17 = new ArrayList();
            Iterator it13 = arrayList15.iterator();
            m3 m3Var14 = m3Var9;
            Object obj8 = null;
            Object objL2 = null;
            while (it13.hasNext()) {
                Iterator it14 = it13;
                o oVar3 = (o) it13.next();
                boolean zB = oVar3.b();
                m3 m3Var15 = m3Var13;
                m3 m3Var16 = oVar3.f7082a;
                if (zB) {
                    map.put(m3Var16, Boolean.FALSE);
                    oVar3.a();
                    view = view9;
                    objL = obj8;
                    obj = obj6;
                    objL2 = objL2;
                    view2 = view6;
                    l3Var4 = l3Var9;
                    m3Var = m3Var14;
                    l3Var3 = l3Var8;
                } else {
                    Object obj9 = objL2;
                    Object objG = b3Var4.g(oVar3.f7100c);
                    boolean z27 = obj6 != null && (m3Var16 == m3Var8 || m3Var16 == m3Var14);
                    if (objG == null) {
                        if (!z27) {
                            map.put(m3Var16, Boolean.FALSE);
                            oVar3.a();
                        }
                        view = view9;
                        objL = obj8;
                        obj = obj6;
                        objL2 = obj9;
                        view2 = view6;
                        l3Var4 = l3Var9;
                        l3Var3 = l3Var8;
                    } else {
                        obj = obj6;
                        ArrayList arrayList18 = new ArrayList();
                        Object obj10 = obj8;
                        j(arrayList18, m3Var16.f7077c.mView);
                        if (z27) {
                            if (m3Var16 == m3Var8) {
                                arrayList18.removeAll(arrayList14);
                            } else {
                                arrayList18.removeAll(arrayList16);
                            }
                        }
                        if (arrayList18.isEmpty()) {
                            b3Var4.a(objG, view9);
                            l3Var3 = l3Var8;
                        } else {
                            b3Var4.b(objG, arrayList18);
                            b3Var4.q(objG, objG, arrayList18, null, null, null, null);
                            l3Var3 = l3Var8;
                            if (m3Var16.f7075a == l3Var3) {
                                b3Var4.p(objG, m3Var16.f7077c.mView, arrayList18);
                                g4.p0.a(viewGroup, new k(this, arrayList18));
                            }
                        }
                        view = view9;
                        l3Var4 = l3Var9;
                        if (m3Var16.f7075a == l3Var4) {
                            arrayList17.addAll(arrayList18);
                            if (z26) {
                                b3Var4.r(objG, rect5);
                            }
                            view2 = view6;
                        } else {
                            view2 = view6;
                            b3Var4.s(objG, view2);
                        }
                        map.put(m3Var16, Boolean.TRUE);
                        if (oVar3.f7101d) {
                            objL = b3Var4.l(obj10, objG, null);
                            objL2 = obj9;
                        } else {
                            objL = obj10;
                            objL2 = b3Var4.l(obj9, objG, null);
                        }
                    }
                    m3Var = m3Var15;
                }
                l3Var9 = l3Var4;
                view6 = view2;
                l3Var8 = l3Var3;
                m3Var14 = m3Var;
                view9 = view;
                obj6 = obj;
                m3Var13 = m3Var15;
                obj8 = objL;
                it13 = it14;
            }
            m3 m3Var17 = m3Var13;
            l3Var2 = l3Var8;
            Object obj11 = obj6;
            Object objK = b3Var4.k(obj8, objL2, obj11);
            Iterator it15 = arrayList15.iterator();
            while (it15.hasNext()) {
                o oVar4 = (o) it15.next();
                if (!oVar4.b()) {
                    m3 m3Var18 = oVar4.f7082a;
                    m3 m3Var19 = m3Var17;
                    if (obj11 == null || !(m3Var18 == m3Var8 || m3Var18 == m3Var19)) {
                        it = it15;
                        z18 = false;
                    } else {
                        it = it15;
                        z18 = true;
                    }
                    if (oVar4.f7100c != null || z18) {
                        WeakHashMap weakHashMap = g4.o1.f235921a;
                        if (g4.a1.c(viewGroup)) {
                            b3Var4.t(m3Var18.f7077c, objK, oVar4.f7083b, new l(this, oVar4));
                        } else {
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Objects.toString(viewGroup);
                                Objects.toString(m3Var18);
                            }
                            oVar4.a();
                        }
                    }
                    it15 = it;
                    m3Var17 = m3Var19;
                }
            }
            WeakHashMap weakHashMap2 = g4.o1.f235921a;
            if (g4.a1.c(viewGroup)) {
                r2.k(arrayList17, 4);
                ArrayList arrayListM = b3Var4.m(arrayList16);
                b3Var4.c(viewGroup, objK);
                b3Var4.u(this.f7095a, arrayList14, arrayList16, arrayListM, bVar5);
                z17 = false;
                r2.k(arrayList17, 0);
                b3Var4.w(obj11, arrayList14, arrayList16);
            } else {
                z17 = false;
            }
        }
        boolean zContainsValue = map.containsValue(Boolean.TRUE);
        Context context = viewGroup.getContext();
        ArrayList arrayList19 = new ArrayList();
        Iterator it16 = arrayList.iterator();
        boolean z28 = z17;
        while (it16.hasNext()) {
            m mVar = (m) it16.next();
            if (mVar.b()) {
                mVar.a();
            } else {
                p0 p0VarC = mVar.c(context);
                if (p0VarC == null) {
                    mVar.a();
                } else {
                    Animator animator = p0VarC.f7124b;
                    if (animator == null) {
                        arrayList19.add(mVar);
                    } else {
                        m3 m3Var20 = mVar.f7082a;
                        Fragment fragment3 = m3Var20.f7077c;
                        if (Boolean.TRUE.equals(map.get(m3Var20))) {
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Objects.toString(fragment3);
                            }
                            mVar.a();
                        } else {
                            boolean z29 = m3Var20.f7075a == l3Var2 ? true : z17;
                            ArrayList arrayList20 = arrayList2;
                            if (z29) {
                                arrayList20.remove(m3Var20);
                            }
                            View view10 = fragment3.mView;
                            viewGroup.startViewTransition(view10);
                            animator.addListener(new d(this, viewGroup, view10, z29, m3Var20, mVar));
                            animator.setTarget(view10);
                            animator.start();
                            mVar.f7083b.b(new e(this, animator));
                            arrayList2 = arrayList20;
                            z17 = false;
                            z28 = true;
                        }
                    }
                }
            }
        }
        ArrayList arrayList21 = arrayList2;
        Iterator it17 = arrayList19.iterator();
        while (it17.hasNext()) {
            m mVar2 = (m) it17.next();
            m3 m3Var21 = mVar2.f7082a;
            Fragment fragment4 = m3Var21.f7077c;
            if (zContainsValue) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(fragment4);
                }
                mVar2.a();
            } else if (z28) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(fragment4);
                }
                mVar2.a();
            } else {
                View view11 = fragment4.mView;
                p0 p0VarC2 = mVar2.c(context);
                p0VarC2.getClass();
                Animation animation = p0VarC2.f7123a;
                animation.getClass();
                if (m3Var21.f7075a != l3.REMOVED) {
                    view11.startAnimation(animation);
                    mVar2.a();
                } else {
                    viewGroup.startViewTransition(view11);
                    q0 q0Var = new q0(animation, viewGroup, view11);
                    q0Var.setAnimationListener(new g(this, viewGroup, view11, mVar2));
                    view11.startAnimation(q0Var);
                }
                mVar2.f7083b.b(new h(this, view11, viewGroup, mVar2));
            }
        }
        Iterator it18 = arrayList21.iterator();
        while (it18.hasNext()) {
            m3 m3Var22 = (m3) it18.next();
            m3Var22.f7075a.a(m3Var22.f7077c.mView);
        }
        arrayList21.clear();
    }

    public void j(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (g4.t1.b(viewGroup)) {
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt.getVisibility() == 0) {
                j(arrayList, childAt);
            }
        }
    }

    public void k(Map map, View view) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        String strK = g4.d1.k(view);
        if (strK != null) {
            map.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = viewGroup.getChildAt(i16);
                if (childAt.getVisibility() == 0) {
                    k(map, childAt);
                }
            }
        }
    }

    public void l(t0.b bVar, Collection collection) {
        Iterator it = ((t0.i) bVar.entrySet()).iterator();
        while (true) {
            t0.k kVar = (t0.k) it;
            if (!kVar.hasNext()) {
                return;
            }
            kVar.next();
            View view = (View) kVar.getValue();
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (!collection.contains(g4.d1.k(view))) {
                kVar.remove();
            }
        }
    }
}
