package n5;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b3;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class c0 extends b3 {
    public static boolean y(Transition transition) {
        return (b3.j(transition.f8067h) && b3.j(transition.f8069m) && b3.j(transition.f8070n)) ? false : true;
    }

    @Override // androidx.fragment.app.b3
    public void a(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).c(view);
        }
    }

    @Override // androidx.fragment.app.b3
    public void b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i16 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.K.size();
            while (i16 < size) {
                b((i16 < 0 || i16 >= transitionSet.K.size()) ? null : (Transition) transitionSet.K.get(i16), arrayList);
                i16++;
            }
            return;
        }
        if (y(transition) || !b3.j(transition.f8068i)) {
            return;
        }
        int size2 = arrayList.size();
        while (i16 < size2) {
            transition.c((View) arrayList.get(i16));
            i16++;
        }
    }

    @Override // androidx.fragment.app.b3
    public void c(ViewGroup viewGroup, Object obj) {
        g1.a(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.b3
    public boolean e(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.b3
    public Object g(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.b3
    public Object k(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.Y(transition);
            transitionSet.Y(transition2);
            transitionSet.b0(1);
            transition = transitionSet;
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet2 = new TransitionSet();
        if (transition != null) {
            transitionSet2.Y(transition);
        }
        transitionSet2.Y(transition3);
        return transitionSet2;
    }

    @Override // androidx.fragment.app.b3
    public Object l(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.Y((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.Y((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.Y((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.b3
    public void n(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).E(view);
        }
    }

    @Override // androidx.fragment.app.b3
    public void o(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i16 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.K.size();
            while (i16 < size) {
                o((i16 < 0 || i16 >= transitionSet.K.size()) ? null : (Transition) transitionSet.K.get(i16), arrayList, arrayList2);
                i16++;
            }
            return;
        }
        if (y(transition)) {
            return;
        }
        ArrayList arrayList3 = transition.f8068i;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i16 < size2) {
            transition.c((View) arrayList2.get(i16));
            i16++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                transition.E((View) arrayList.get(size3));
            }
        }
    }

    @Override // androidx.fragment.app.b3
    public void p(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).a(new z(this, view, arrayList));
    }

    @Override // androidx.fragment.app.b3
    public void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).a(new a0(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.b3
    public void r(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).L(new b0(this, rect));
        }
    }

    @Override // androidx.fragment.app.b3
    public void s(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            i(view, rect);
            ((Transition) obj).L(new y(this, rect));
        }
    }

    @Override // androidx.fragment.app.b3
    public void v(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        ArrayList arrayList2 = transitionSet.f8068i;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            b3.d(arrayList2, (View) arrayList.get(i16));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.b3
    public void w(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            ArrayList arrayList3 = transitionSet.f8068i;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            o(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.b3
    public Object x(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.Y((Transition) obj);
        return transitionSet;
    }
}
