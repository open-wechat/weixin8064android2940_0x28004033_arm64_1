package k55;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.kk;
import com.tencent.mm.ui.ok;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class a0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286403d;

    public a0(k0 k0Var) {
        this.f286403d = k0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, ClassNotFoundException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        k0 k0Var = this.f286403d;
        View.OnTouchListener onTouchListener = k0Var.f286480p;
        boolean z16 = false;
        boolean zOnTouch = onTouchListener != null ? onTouchListener.onTouch(view, motionEvent) : false;
        if (k0Var.f286490z) {
            k0Var.E = (int) motionEvent.getX();
            k0Var.F = (int) motionEvent.getY();
            motionEvent.getRawY();
            k0Var.getClass();
            int action = motionEvent.getAction();
            if (action == 0) {
                k0Var.D = false;
                if (k0Var.f286464J) {
                    TextView textView = k0Var.f286472h;
                    try {
                        Field declaredField = TextView.class.getDeclaredField("mEditor");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(textView);
                        Method method = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class).invoke(Class.forName("android.widget.Editor"), "getEmailPopupWindow", null);
                        method.setAccessible(true);
                        method.invoke(obj, new Object[0]);
                        kk.c("SelectableEditTextHelper", "getEmailPopupWindow succ", new Object[0]);
                    } catch (InvocationTargetException e16) {
                        kk.d("SelectableEditTextHelper", e16, "getEmailPopupWindow err", new Object[0]);
                    } catch (Throwable th6) {
                        kk.d("SelectableEditTextHelper", th6, "getEmailPopupWindow err", new Object[0]);
                    }
                    k0Var.f286464J = false;
                }
                TextView textView2 = k0Var.f286472h;
                kotlin.jvm.internal.o.g(textView2, "textView");
                try {
                    kk.a("SelectableEditTextHelper", "setInsertionDisabled", new Object[0]);
                    Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(textView2);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    Field declaredField3 = cls.getDeclaredField("mInsertionControllerEnabled");
                    declaredField3.setAccessible(true);
                    Boolean bool = Boolean.FALSE;
                    declaredField3.set(obj2, bool);
                    Field declaredField4 = cls.getDeclaredField("mSelectionControllerEnabled");
                    declaredField4.setAccessible(true);
                    declaredField4.set(obj2, bool);
                } catch (Exception e17) {
                    kk.b("SelectableEditTextHelper", "setInsertionDisabled error msg:%s", e17.getMessage());
                }
            } else if (action != 1) {
                if (action == 2) {
                    if (ok.g() && k0Var.D) {
                        ie0.a.i(true, this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                        return true;
                    }
                    if (k0Var.G != k0Var.f286472h.getScrollY()) {
                        k0Var.C = true;
                        int iF = k0Var.f();
                        if (k0Var.B && !k0Var.f286487w) {
                            k0Var.getClass();
                            if (iF > 0) {
                                k0Var.N = iF;
                                k0Var.f286487w = true;
                                k0Var.e(k0Var.g());
                                k0Var.c(k0Var.f286466b);
                                k0Var.c(k0Var.f286467c);
                                k0Var.d();
                            }
                        }
                    }
                }
            } else if (k0Var.C) {
                k0Var.C = false;
                if (k0Var.B && k0Var.f286487w) {
                    k0Var.f286487w = false;
                    k0Var.r(k0Var.N);
                    k0Var.N = 0;
                }
                ie0.a.i(true, this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                return true;
            }
            k0Var.G = k0Var.f286472h.getScrollY();
        } else {
            z16 = zOnTouch;
        }
        ie0.a.i(z16, this, "com/tencent/mm/ui/widget/edittext/SelectableEditTextHelper$init$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
