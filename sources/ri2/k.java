package ri2;

import android.os.Build;
import android.view.Display;
import android.view.Window;

/* loaded from: classes11.dex */
public abstract class k {
    public static final int a(Window window) {
        Display display;
        kotlin.jvm.internal.o.g(window, "<this>");
        float refreshRate = (Build.VERSION.SDK_INT < 30 || (display = window.getContext().getDisplay()) == null) ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : display.getRefreshRate();
        return fi5.d.b(refreshRate);
    }
}
