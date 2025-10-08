package l65;

import android.graphics.Rect;

/* loaded from: classes10.dex */
public abstract class p {
    public static final void a(Rect rect, Rect target) {
        kotlin.jvm.internal.o.g(rect, "<this>");
        kotlin.jvm.internal.o.g(target, "target");
        float fWidth = (target.width() * 1.0f) / rect.width();
        float fHeight = (target.height() * 1.0f) / rect.height();
        if (fWidth > fHeight) {
            int iHeight = (int) (((rect.height() * fWidth) - target.height()) / 2);
            rect.set(target);
            rect.top -= iHeight;
            rect.bottom += iHeight;
            return;
        }
        int iWidth = (int) (((rect.width() * fHeight) - target.width()) / 2);
        rect.set(target);
        rect.left -= iWidth;
        rect.right += iWidth;
    }

    public static final void b(Rect rect, float f16) {
        kotlin.jvm.internal.o.g(rect, "<this>");
        rect.bottom = (int) (rect.bottom * f16);
        rect.left = (int) (rect.left * f16);
        rect.right = (int) (rect.right * f16);
        rect.top = (int) (rect.top * f16);
    }
}
