package cb5;

import android.view.View;

/* loaded from: classes14.dex */
public final class p implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ q f21973d;

    public p(q qVar) {
        this.f21973d = qVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f21973d.f21984h.a();
    }
}
