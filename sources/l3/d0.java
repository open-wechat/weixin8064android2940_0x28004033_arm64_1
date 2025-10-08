package l3;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes12.dex */
public final class d0 extends e0 {
    @Override // l3.e0, l3.c0
    public void a(View composeView, int i16, int i17) {
        kotlin.jvm.internal.o.g(composeView, "composeView");
        composeView.setSystemGestureExclusionRects(ph5.c0.k(new Rect(0, 0, i16, i17)));
    }
}
