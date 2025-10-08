package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes12.dex */
public final class y implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ x f6510d;

    public y(x xVar) {
        this.f6510d = xVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        x xVar = this.f6510d;
        xVar.f6483h.removeCallbacks(xVar.A);
    }
}
