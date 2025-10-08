package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public abstract class r2 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f7142a = {0, 3, 0, 1, 5, 4, 7, 6, 9, 8, 10};

    /* renamed from: b, reason: collision with root package name */
    public static final b3 f7143b = new x2();

    /* renamed from: c, reason: collision with root package name */
    public static final b3 f7144c;

    static {
        b3 b3Var;
        try {
            b3Var = (b3) n5.c0.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            b3Var = null;
        }
        f7144c = b3Var;
    }

    public static void a(ArrayList arrayList, t0.b bVar, Collection collection) {
        for (int i16 = bVar.f360074f - 1; i16 >= 0; i16--) {
            View view = (View) bVar.j(i16);
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (collection.contains(g4.d1.k(view))) {
                arrayList.add(view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(androidx.fragment.app.a r8, androidx.fragment.app.h2 r9, android.util.SparseArray r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.r2.b(androidx.fragment.app.a, androidx.fragment.app.h2, android.util.SparseArray, boolean, boolean):void");
    }

    public static void c(Fragment fragment, Fragment fragment2, boolean z16, t0.b bVar, boolean z17) {
        if (z16) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    public static t0.b d(b3 b3Var, t0.b bVar, Object obj, q2 q2Var) {
        ArrayList arrayList;
        Fragment fragment = q2Var.f7131a;
        View view = fragment.getView();
        if (bVar.isEmpty() || obj == null || view == null) {
            bVar.clear();
            return null;
        }
        t0.b bVar2 = new t0.b();
        b3Var.h(bVar2, view);
        a aVar = q2Var.f7133c;
        if (q2Var.f7132b) {
            fragment.getExitTransitionCallback();
            arrayList = aVar.f7033n;
        } else {
            fragment.getEnterTransitionCallback();
            arrayList = aVar.f7034o;
        }
        if (arrayList != null) {
            t0.m.k(bVar2, arrayList);
            t0.m.k(bVar2, bVar.values());
        }
        int i16 = bVar.f360074f;
        while (true) {
            i16--;
            if (i16 < 0) {
                return bVar2;
            }
            if (!bVar2.containsKey((String) bVar.j(i16))) {
                bVar.i(i16);
            }
        }
    }

    public static t0.b e(b3 b3Var, t0.b bVar, Object obj, q2 q2Var) {
        ArrayList arrayList;
        if (bVar.isEmpty() || obj == null) {
            bVar.clear();
            return null;
        }
        Fragment fragment = q2Var.f7134d;
        t0.b bVar2 = new t0.b();
        b3Var.h(bVar2, fragment.requireView());
        a aVar = q2Var.f7136f;
        if (q2Var.f7135e) {
            fragment.getEnterTransitionCallback();
            arrayList = aVar.f7034o;
        } else {
            fragment.getExitTransitionCallback();
            arrayList = aVar.f7033n;
        }
        if (arrayList != null) {
            t0.m.k(bVar2, arrayList);
        }
        t0.m.k(bVar, bVar2.keySet());
        return bVar2;
    }

    public static b3 f(Fragment fragment, Fragment fragment2) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        if (fragment != null) {
            Object exitTransition = fragment.getExitTransition();
            if (exitTransition != null) {
                arrayList.add(exitTransition);
            }
            Object returnTransition = fragment.getReturnTransition();
            if (returnTransition != null) {
                arrayList.add(returnTransition);
            }
            Object sharedElementReturnTransition = fragment.getSharedElementReturnTransition();
            if (sharedElementReturnTransition != null) {
                arrayList.add(sharedElementReturnTransition);
            }
        }
        if (fragment2 != null) {
            Object enterTransition = fragment2.getEnterTransition();
            if (enterTransition != null) {
                arrayList.add(enterTransition);
            }
            Object reenterTransition = fragment2.getReenterTransition();
            if (reenterTransition != null) {
                arrayList.add(reenterTransition);
            }
            Object sharedElementEnterTransition = fragment2.getSharedElementEnterTransition();
            if (sharedElementEnterTransition != null) {
                arrayList.add(sharedElementEnterTransition);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        b3 b3Var = f7143b;
        int size = arrayList.size();
        boolean z17 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                z16 = true;
                break;
            }
            if (!b3Var.e(arrayList.get(i16))) {
                z16 = false;
                break;
            }
            i16++;
        }
        if (z16) {
            return b3Var;
        }
        b3 b3Var2 = f7144c;
        if (b3Var2 != null) {
            int size2 = arrayList.size();
            int i17 = 0;
            while (true) {
                if (i17 >= size2) {
                    z17 = true;
                    break;
                }
                if (!b3Var2.e(arrayList.get(i17))) {
                    break;
                }
                i17++;
            }
            if (z17) {
                return b3Var2;
            }
        }
        throw new IllegalArgumentException("Invalid Transition types");
    }

    public static ArrayList g(b3 b3Var, Object obj, Fragment fragment, ArrayList arrayList, View view) {
        if (obj == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        View view2 = fragment.getView();
        if (view2 != null) {
            b3Var.f(arrayList2, view2);
        }
        if (arrayList != null) {
            arrayList2.removeAll(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        arrayList2.add(view);
        b3Var.b(obj, arrayList2);
        return arrayList2;
    }

    public static View h(t0.b bVar, q2 q2Var, Object obj, boolean z16) {
        ArrayList arrayList;
        a aVar = q2Var.f7133c;
        if (obj == null || bVar == null || (arrayList = aVar.f7033n) == null || arrayList.isEmpty()) {
            return null;
        }
        return (View) bVar.getOrDefault(z16 ? (String) aVar.f7033n.get(0) : (String) aVar.f7034o.get(0), null);
    }

    public static Object i(b3 b3Var, Object obj, Object obj2, Object obj3, Fragment fragment, boolean z16) {
        return (obj == null || obj2 == null || fragment == null) ? true : z16 ? fragment.getAllowReturnTransitionOverlap() : fragment.getAllowEnterTransitionOverlap() ? b3Var.l(obj2, obj, obj3) : b3Var.k(obj2, obj, obj3);
    }

    public static void j(b3 b3Var, Object obj, Object obj2, t0.b bVar, boolean z16, a aVar) {
        ArrayList arrayList = aVar.f7033n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        View view = (View) bVar.getOrDefault(z16 ? (String) aVar.f7034o.get(0) : (String) aVar.f7033n.get(0), null);
        b3Var.s(obj, view);
        if (obj2 != null) {
            b3Var.s(obj2, view);
        }
    }

    public static void k(ArrayList arrayList, int i16) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            View view = (View) arrayList.get(size);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "androidx/fragment/app/FragmentTransition", "setViewVisibility", "(Ljava/util/ArrayList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "androidx/fragment/app/FragmentTransition", "setViewVisibility", "(Ljava/util/ArrayList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04c7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void l(android.content.Context r40, androidx.fragment.app.s0 r41, java.util.ArrayList r42, java.util.ArrayList r43, int r44, int r45, boolean r46, androidx.fragment.app.p2 r47) {
        /*
            Method dump skipped, instructions count: 1242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.r2.l(android.content.Context, androidx.fragment.app.s0, java.util.ArrayList, java.util.ArrayList, int, int, boolean, androidx.fragment.app.p2):void");
    }
}
