package fj3;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes6.dex */
public final class i implements g {
    @Override // fj3.g
    public Rect a(u drawer) {
        View viewA;
        kotlin.jvm.internal.o.g(drawer, "drawer");
        Rect rect = new Rect();
        gj3.c headerComponent = drawer.getHeaderComponent();
        if (headerComponent != null && (viewA = headerComponent.a()) != null) {
            viewA.getGlobalVisibleRect(rect);
        }
        return rect;
    }
}
