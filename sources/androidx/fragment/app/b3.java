package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class b3 {
    public static void d(List list, View view) {
        boolean z16;
        boolean z17;
        int size = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                z16 = false;
                break;
            } else {
                if (list.get(i16) == view) {
                    z16 = true;
                    break;
                }
                i16++;
            }
        }
        if (z16) {
            return;
        }
        list.add(view);
        for (int i17 = size; i17 < list.size(); i17++) {
            View view2 = (View) list.get(i17);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i18 = 0; i18 < childCount; i18++) {
                    View childAt = viewGroup.getChildAt(i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 >= size) {
                            z17 = false;
                            break;
                        } else {
                            if (list.get(i19) == childAt) {
                                z17 = true;
                                break;
                            }
                            i19++;
                        }
                    }
                    if (!z17) {
                        list.add(childAt);
                    }
                }
            }
        }
    }

    public static boolean j(List list) {
        return list == null || list.isEmpty();
    }

    public abstract void a(Object obj, View view);

    public abstract void b(Object obj, ArrayList arrayList);

    public abstract void c(ViewGroup viewGroup, Object obj);

    public abstract boolean e(Object obj);

    public void f(ArrayList arrayList, View view) {
        if (view.getVisibility() == 0) {
            if (!(view instanceof ViewGroup)) {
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
                f(arrayList, viewGroup.getChildAt(i16));
            }
        }
    }

    public abstract Object g(Object obj);

    public void h(Map map, View view) {
        if (view.getVisibility() == 0) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            String strK = g4.d1.k(view);
            if (strK != null) {
                map.put(strK, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i16 = 0; i16 < childCount; i16++) {
                    h(map, viewGroup.getChildAt(i16));
                }
            }
        }
    }

    public void i(View view, Rect rect) {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(view)) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            view.getRootView().getLocationOnScreen(new int[2]);
            rectF.offset(r1[0], r1[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public abstract Object k(Object obj, Object obj2, Object obj3);

    public abstract Object l(Object obj, Object obj2, Object obj3);

    public ArrayList m(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view = (View) arrayList.get(i16);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            arrayList2.add(g4.d1.k(view));
            g4.d1.v(view, null);
        }
        return arrayList2;
    }

    public abstract void n(Object obj, View view);

    public abstract void o(Object obj, ArrayList arrayList, ArrayList arrayList2);

    public abstract void p(Object obj, View view, ArrayList arrayList);

    public abstract void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    public abstract void r(Object obj, Rect rect);

    public abstract void s(Object obj, View view);

    public void t(Fragment fragment, Object obj, c4.h hVar, Runnable runnable) {
        runnable.run();
    }

    public void u(View view, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Map map) {
        int size = arrayList2.size();
        ArrayList arrayList4 = new ArrayList();
        for (int i16 = 0; i16 < size; i16++) {
            View view2 = (View) arrayList.get(i16);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            String strK = g4.d1.k(view2);
            arrayList4.add(strK);
            if (strK != null) {
                g4.d1.v(view2, null);
                String str = (String) map.get(strK);
                int i17 = 0;
                while (true) {
                    if (i17 >= size) {
                        break;
                    }
                    if (str.equals(arrayList3.get(i17))) {
                        g4.d1.v((View) arrayList2.get(i17), strK);
                        break;
                    }
                    i17++;
                }
            }
        }
        g4.p0.a(view, new y2(this, size, arrayList2, arrayList3, arrayList, arrayList4));
    }

    public abstract void v(Object obj, View view, ArrayList arrayList);

    public abstract void w(Object obj, ArrayList arrayList, ArrayList arrayList2);

    public abstract Object x(Object obj);
}
