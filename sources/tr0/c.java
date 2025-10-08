package tr0;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.o;
import sr0.z2;

/* loaded from: classes12.dex */
public interface c {
    void c(Canvas canvas, z2 z2Var);

    default boolean d(RectF borderRect, Rect screenVisibleRect) {
        o.g(borderRect, "borderRect");
        o.g(screenVisibleRect, "screenVisibleRect");
        return borderRect.left < ((float) screenVisibleRect.right) && ((float) screenVisibleRect.left) < borderRect.right && borderRect.top < ((float) screenVisibleRect.bottom) && ((float) screenVisibleRect.top) < borderRect.bottom;
    }
}
