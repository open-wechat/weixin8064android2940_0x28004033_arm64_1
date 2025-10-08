package nf2;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import s65.x;

/* loaded from: classes3.dex */
public final class c extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), x.a(view.getContext(), 1.0f));
    }
}
