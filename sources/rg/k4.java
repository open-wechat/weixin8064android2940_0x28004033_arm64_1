package rg;

import android.view.ViewTreeObserver;
import android.view.ViewTreeObserverCopyOnWriteArrayWrap;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class k4 {

    /* renamed from: a, reason: collision with root package name */
    public static final k4 f345325a = new k4();

    /* renamed from: b, reason: collision with root package name */
    public static Class f345326b;

    /* renamed from: c, reason: collision with root package name */
    public static Field f345327c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f345328d;

    /* renamed from: e, reason: collision with root package name */
    public static Field f345329e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f345330f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f345331g;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f345330f = oh5.h.b(iVar, i4.f345314d);
        f345331g = oh5.h.b(iVar, j4.f345317d);
    }

    public static /* synthetic */ void b(k4 k4Var, ViewTreeObserver viewTreeObserver, String str, Class cls, di5.a aVar, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            aVar = h4.f345306d;
        }
        k4Var.a(viewTreeObserver, str, cls, aVar);
    }

    public final void a(ViewTreeObserver viewTreeObserver, String str, Class cls, di5.a aVar) {
        List list;
        try {
            HashMap map = (HashMap) f345330f.getValue();
            Object obj = map.get(str);
            Object obj2 = obj;
            if (obj == null) {
                Field declaredField = viewTreeObserver.getClass().getDeclaredField(str);
                declaredField.setAccessible(true);
                map.put(str, declaredField);
                obj2 = declaredField;
            }
            Field field = (Field) obj2;
            List listB = kotlin.jvm.internal.m0.b(field.get(viewTreeObserver));
            if (listB != null && (listB.isEmpty() ^ true)) {
                kotlin.jvm.internal.o.e(listB, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                kotlin.jvm.internal.m0.b(listB);
                List listQ0 = ph5.n0.Q0(listB);
                if (listB instanceof u3) {
                    listB.clear();
                    list = listB;
                } else {
                    list = (List) aVar.invoke();
                }
                Iterator it = listQ0.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Object objB = y3.f345435d.b(str, next, cls, next != null ? next.getClass().getName() : null);
                    if (objB != null) {
                        next = objB;
                    }
                    list.add(next);
                }
                if (listB != list) {
                    field.set(viewTreeObserver, list);
                    if (d(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "hacking array: " + viewTreeObserver, null);
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.TraversalTracker", th6, "hackCopyOnWriteArrayListListenersErr: " + th6.getMessage(), new Object[0]);
            if (k1.f345319n) {
                zn.a.a(1, "errTrackTraversal", th6, null, "hackCopyOnWriteArrayListListeners", str, cls.getName());
            }
        }
    }

    public final void c(ViewTreeObserver viewTreeObserver, String str, Class cls) {
        List u3Var;
        try {
            HashMap map = (HashMap) f345330f.getValue();
            Object obj = map.get(str);
            Object obj2 = obj;
            if (obj == null) {
                Field declaredField = viewTreeObserver.getClass().getDeclaredField(str);
                declaredField.setAccessible(true);
                map.put(str, declaredField);
                obj2 = declaredField;
            }
            Field field = (Field) obj2;
            Object obj3 = field.get(viewTreeObserver);
            if (obj3 != null) {
                Field declaredField2 = f345329e;
                if (declaredField2 == null) {
                    Class cls2 = f345326b;
                    kotlin.jvm.internal.o.d(cls2);
                    declaredField2 = cls2.getDeclaredField("mData");
                    declaredField2.setAccessible(true);
                    f345329e = declaredField2;
                }
                List listB = kotlin.jvm.internal.m0.b(declaredField2.get(obj3));
                if (listB != null && (listB.isEmpty() ^ true)) {
                    kotlin.jvm.internal.o.e(listB, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
                    kotlin.jvm.internal.m0.b(listB);
                    List listQ0 = ph5.n0.Q0(listB);
                    if (listB instanceof u3) {
                        listB.clear();
                        u3Var = listB;
                    } else {
                        u3Var = new u3();
                    }
                    Iterator it = listQ0.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Object objB = y3.f345435d.b(str, next, cls, next != null ? next.getClass().getName() : null);
                        if (objB != null) {
                            next = objB;
                        }
                        u3Var.add(next);
                    }
                    Object viewTreeObserverCopyOnWriteArrayWrap = obj3.getClass() == f345326b ? new ViewTreeObserverCopyOnWriteArrayWrap(new a4(str, cls, u3Var)) : obj3;
                    if (listB != u3Var) {
                        declaredField2.set(viewTreeObserverCopyOnWriteArrayWrap, u3Var);
                        if (d(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "hacking array dataList: " + viewTreeObserver, null);
                        }
                    }
                    if (obj3 != viewTreeObserverCopyOnWriteArrayWrap) {
                        field.set(viewTreeObserver, viewTreeObserverCopyOnWriteArrayWrap);
                        if (d(str)) {
                            com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.TraversalTracker", "hacking array: " + viewTreeObserver, null);
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.TraversalTracker", th6, "hackCopyOnWriteArrayListenersErr: " + th6.getMessage(), new Object[0]);
            if (k1.f345319n) {
                zn.a.a(1, "errTrackTraversal", th6, null, "hackCopyOnWriteArrayListeners", str, cls.getName());
            }
        }
    }

    public final boolean d(String str) {
        return kotlin.jvm.internal.o.b(str, "mOnPreDrawListeners");
    }
}
