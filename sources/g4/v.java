package g4;

import android.graphics.Rect;
import android.view.Gravity;

/* loaded from: classes10.dex */
public abstract class v {
    public static void a(int i16, int i17, int i18, Rect rect, int i19, int i26, Rect rect2, int i27) {
        Gravity.apply(i16, i17, i18, rect, i19, i26, rect2, i27);
    }

    public static void b(int i16, int i17, int i18, Rect rect, Rect rect2, int i19) {
        Gravity.apply(i16, i17, i18, rect, rect2, i19);
    }

    public static void c(int i16, Rect rect, Rect rect2, int i17) {
        Gravity.applyDisplay(i16, rect, rect2, i17);
    }
}
