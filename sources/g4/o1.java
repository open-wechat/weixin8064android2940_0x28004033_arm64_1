package g4;

import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public abstract class o1 {

    /* renamed from: a */
    public static WeakHashMap f235921a;

    /* renamed from: b */
    public static Field f235922b;

    /* renamed from: c */
    public static boolean f235923c;

    static {
        new AtomicInteger(1);
        f235921a = null;
        f235923c = false;
        new WeakHashMap();
    }

    public static b2 a(View view) {
        if (f235921a == null) {
            f235921a = new WeakHashMap();
        }
        b2 b2Var = (b2) f235921a.get(view);
        if (b2Var != null) {
            return b2Var;
        }
        b2 b2Var2 = new b2(view);
        f235921a.put(view, b2Var2);
        return b2Var2;
    }

    public static v2 b(View view, v2 v2Var) {
        WindowInsets windowInsetsG = v2Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = b1.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return v2.h(windowInsetsA, view);
            }
        }
        return v2Var;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = n1.f235917d;
        n1 n1Var = (n1) view.getTag(R.id.nxd);
        if (n1Var == null) {
            n1Var = new n1();
            view.setTag(R.id.nxd, n1Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = n1Var.f235918a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = n1.f235917d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (n1Var.f235918a == null) {
                        n1Var.f235918a = new WeakHashMap();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList arrayList3 = n1.f235917d;
                        View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            n1Var.f235918a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                n1Var.f235918a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View viewA = n1Var.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (n1Var.f235919b == null) {
                    n1Var.f235919b = new SparseArray();
                }
                n1Var.f235919b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static void d(View view) {
        c cVarE = e(view);
        if (cVarE == null) {
            cVarE = new c();
        }
        l(view, cVarE);
    }

    public static c e(View view) {
        View.AccessibilityDelegate accessibilityDelegateF = f(view);
        if (accessibilityDelegateF == null) {
            return null;
        }
        return accessibilityDelegateF instanceof a ? ((a) accessibilityDelegateF).f235870a : new c(accessibilityDelegateF);
    }

    public static View.AccessibilityDelegate f(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return i1.a(view);
        }
        if (f235923c) {
            return null;
        }
        if (f235922b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f235922b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f235923c = true;
                return null;
            }
        }
        try {
            Object obj = f235922b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f235923c = true;
            return null;
        }
    }

    public static CharSequence g(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = h1.b(view);
        } else {
            tag = view.getTag(R.id.nwi);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static void h(View view, int i16) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z16 = g(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (a1.a(view) != 0 || z16) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z16 ? 32 : 2048);
                a1.g(accessibilityEventObtain, i16);
                if (z16) {
                    accessibilityEventObtain.getText().add(g(view));
                    if (x0.c(view) == 0) {
                        x0.s(view, 1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i16 != 32) {
                if (view.getParent() != null) {
                    try {
                        a1.e(view.getParent(), view, view, i16);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            a1.g(accessibilityEventObtain2, i16);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(g(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static v2 i(View view, v2 v2Var) {
        WindowInsets windowInsetsG = v2Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsB = b1.b(view, windowInsetsG);
            if (!windowInsetsB.equals(windowInsetsG)) {
                return v2.h(windowInsetsB, view);
            }
        }
        return v2Var;
    }

    public static void j(int i16, View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.nwf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.nwf, arrayList);
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            if (((AccessibilityNodeInfo.AccessibilityAction) ((h4.f) arrayList.get(i17)).f258873a).getId() == i16) {
                arrayList.remove(i17);
                return;
            }
        }
    }

    public static void k(View view, h4.f fVar, CharSequence charSequence, h4.a0 a0Var) {
        if (a0Var == null && charSequence == null) {
            j(((AccessibilityNodeInfo.AccessibilityAction) fVar.f258873a).getId(), view);
            h(view, 0);
            return;
        }
        h4.f fVar2 = new h4.f(null, fVar.f258874b, charSequence, a0Var, fVar.f258875c);
        d(view);
        j(((AccessibilityNodeInfo.AccessibilityAction) fVar2.f258873a).getId(), view);
        ArrayList arrayList = (ArrayList) view.getTag(R.id.nwf);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.nwf, arrayList);
        }
        arrayList.add(fVar2);
        h(view, 0);
    }

    public static void l(View view, c cVar) {
        if (cVar == null && (f(view) instanceof a)) {
            cVar = new c();
        }
        if (x0.c(view) == 0) {
            x0.s(view, 1);
        }
        view.setAccessibilityDelegate(cVar == null ? null : cVar.getBridge());
    }

    public static void m(View view, float f16) {
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/core/view/ViewCompat", "setAlpha", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "androidx/core/view/ViewCompat", "setAlpha", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public static void n(View view, String[] strArr, o0 o0Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            k1.c(view, strArr, o0Var);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z16 = false;
        if (o0Var != null) {
            f4.h.b(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            int length = strArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    break;
                }
                if (strArr[i16].startsWith("*")) {
                    z16 = true;
                    break;
                }
                i16++;
            }
            f4.h.b(!z16, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(R.id.nx2, strArr);
        view.setTag(R.id.nx1, o0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o(View view, int i16) {
        if (view instanceof g0) {
            ((g0) view).o(i16);
        } else if (i16 == 0) {
            d1.z(view);
        }
    }
}
