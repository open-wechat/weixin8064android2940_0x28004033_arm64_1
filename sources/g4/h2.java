package g4;

import android.view.View;
import android.view.Window;

/* loaded from: classes6.dex */
public abstract class h2 {
    public static void a(Window window, boolean z16) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z16 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }
}
