package bo2;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public final class d implements b {
    @Override // bo2.b
    public Rect O1(q drawer) {
        View viewA;
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        co2.i headerComponent = drawer.getHeaderComponent();
        if (headerComponent != null && (viewA = headerComponent.a()) != null) {
            viewA.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}
