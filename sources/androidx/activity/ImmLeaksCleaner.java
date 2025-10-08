package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import java.lang.reflect.Field;

/* loaded from: classes6.dex */
final class ImmLeaksCleaner implements v {

    /* renamed from: e, reason: collision with root package name */
    public static int f4871e;

    /* renamed from: f, reason: collision with root package name */
    public static Field f4872f;

    /* renamed from: g, reason: collision with root package name */
    public static Field f4873g;

    /* renamed from: h, reason: collision with root package name */
    public static Field f4874h;

    /* renamed from: d, reason: collision with root package name */
    public final Activity f4875d;

    public ImmLeaksCleaner(Activity activity) {
        this.f4875d = activity;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y yVar, m mVar) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (mVar != m.ON_DESTROY) {
            return;
        }
        if (f4871e == 0) {
            try {
                f4871e = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f4873g = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f4874h = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f4872f = declaredField3;
                declaredField3.setAccessible(true);
                f4871e = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f4871e == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f4875d.getSystemService("input_method");
            try {
                Object obj = f4872f.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f4873g.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f4874h.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        } catch (IllegalAccessException unused4) {
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
