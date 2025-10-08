package g4;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f235967a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f235968b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f235969c;

    /* renamed from: d, reason: collision with root package name */
    public static Field f235970d;

    public static boolean a(View view, KeyEvent keyEvent) {
        WeakReference weakReference;
        int iIndexOfKey;
        WeakHashMap weakHashMap = o1.f235921a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = n1.f235917d;
            n1 n1Var = (n1) view.getTag(R.id.nxd);
            if (n1Var == null) {
                n1Var = new n1();
                view.setTag(R.id.nxd, n1Var);
            }
            WeakReference weakReference2 = n1Var.f235920c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                n1Var.f235920c = new WeakReference(keyEvent);
                if (n1Var.f235919b == null) {
                    n1Var.f235919b = new SparseArray();
                }
                SparseArray sparseArray = n1Var.f235919b;
                if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) < 0) {
                    weakReference = null;
                } else {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !a1.b(view2)) {
                        return true;
                    }
                    n1Var.b(view2, keyEvent);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(w wVar, View view, Window.Callback callback, KeyEvent keyEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (wVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return wVar.superDispatchKeyEvent(keyEvent);
        }
        if (!(callback instanceof Activity)) {
            if (!(callback instanceof Dialog)) {
                return (view != null && o1.c(view, keyEvent)) || wVar.superDispatchKeyEvent(keyEvent);
            }
            Dialog dialog = (Dialog) callback;
            if (!f235969c) {
                try {
                    Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                    f235970d = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused) {
                }
                f235969c = true;
            }
            Field field = f235970d;
            if (field != null) {
                try {
                    onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                } catch (IllegalAccessException unused2) {
                }
            } else {
                onKeyListener = null;
            }
            if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                return true;
            }
            Window window = dialog.getWindow();
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (o1.c(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
        }
        Activity activity = (Activity) callback;
        activity.onUserInteraction();
        Window window2 = activity.getWindow();
        if (window2.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                if (!f235967a) {
                    try {
                        f235968b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                    } catch (NoSuchMethodException unused3) {
                    }
                    f235967a = true;
                }
                Method method = f235968b;
                if (method != null) {
                    try {
                        Object objInvoke = method.invoke(actionBar, keyEvent);
                        if (objInvoke != null) {
                            zBooleanValue = ((Boolean) objInvoke).booleanValue();
                        }
                    } catch (IllegalAccessException | InvocationTargetException unused4) {
                    }
                }
                if (zBooleanValue) {
                    return true;
                }
            }
        }
        if (window2.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView2 = window2.getDecorView();
        if (o1.c(decorView2, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView2 != null ? decorView2.getKeyDispatcherState() : null, activity);
    }
}
