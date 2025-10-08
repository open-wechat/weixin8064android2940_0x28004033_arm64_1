package ue;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import g4.e1;
import g4.o1;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public abstract class p {
    public static boolean a(Context context) {
        InputMethodManager inputMethodManager;
        Activity activityA;
        View currentFocus;
        IBinder windowToken;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null || (activityA = mt4.a.a(context)) == null || (currentFocus = activityA.getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return false;
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 > 34 || (i16 == 34 && ("VanillaIceCream".equals(Build.VERSION.RELEASE_OR_CODENAME) || "15".equals(Build.VERSION.RELEASE_OR_CODENAME)))) {
            try {
                WeakHashMap weakHashMap = o1.f235921a;
                if (!e1.a(currentFocus).f235962a.p(8)) {
                    return false;
                }
            } catch (NullPointerException unused) {
            }
        }
        try {
            return inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        } catch (IllegalArgumentException | IllegalStateException unused2) {
            return false;
        }
    }
}
