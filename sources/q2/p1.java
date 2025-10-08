package q2;

import androidx.compose.ui.platform.AndroidComposeView;

/* loaded from: classes12.dex */
public abstract class p1 {
    public static void a(r1 r1Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) r1Var;
        di5.a aVar = z16 ? androidComposeView.E1 : null;
        d1 d1Var = androidComposeView.f6133J;
        if (d1Var.e(aVar)) {
            androidComposeView.requestLayout();
        }
        d1Var.b(false);
    }
}
