package g4;

import android.view.KeyEvent;
import android.view.View;
import android.view.autofill.AutofillId;
import com.tencent.mm.R;
import java.util.Objects;

/* loaded from: classes12.dex */
public abstract class h1 {
    public static void a(View view, final m1 m1Var) {
        t0.n nVar = (t0.n) view.getTag(R.id.nxe);
        if (nVar == null) {
            nVar = new t0.n();
            view.setTag(R.id.nxe, nVar);
        }
        Objects.requireNonNull(m1Var);
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener(m1Var) { // from class: g4.h1$$a
            @Override // android.view.View.OnUnhandledKeyEventListener
            public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                throw null;
            }
        };
        nVar.put(m1Var, onUnhandledKeyEventListener);
        view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, m1 m1Var) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        t0.n nVar = (t0.n) view.getTag(R.id.nxe);
        if (nVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) nVar.getOrDefault(m1Var, null)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i16) {
        return (T) view.requireViewById(i16);
    }

    public static void g(View view, boolean z16) {
        view.setAccessibilityHeading(z16);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, AutofillId autofillId) {
        view.setAutofillId(autofillId);
    }

    public static void j(View view, boolean z16) {
        view.setScreenReaderFocusable(z16);
    }
}
