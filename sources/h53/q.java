package h53;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes3.dex */
public final class q {
    public q(kotlin.jvm.internal.i iVar) {
    }

    public final float a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return 0.0f;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        Rect rect2 = new Rect(i16, iArr[1], view.getWidth() + i16, iArr[1] + view.getHeight());
        Rect rect3 = new Rect();
        if (!rect3.setIntersect(rect2, rect)) {
            return 0.0f;
        }
        int iWidth = rect3.width() * rect3.height();
        int width = view.getWidth() * view.getHeight();
        if (width <= 0) {
            return 0.0f;
        }
        return iWidth / width;
    }
}
