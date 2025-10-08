package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes12.dex */
public final class l4 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractComposeView f6307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f6308e;

    public l4(AbstractComposeView abstractComposeView, kotlin.jvm.internal.h0 h0Var) {
        this.f6307d = abstractComposeView;
        this.f6308e = h0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        AbstractComposeView abstractComposeView = this.f6307d;
        androidx.lifecycle.y yVarA = androidx.lifecycle.n1.a(abstractComposeView);
        if (yVarA == null) {
            throw new IllegalStateException(("View tree for " + abstractComposeView + " has no ViewTreeLifecycleOwner").toString());
        }
        androidx.lifecycle.o lifecycle = yVarA.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "lco.lifecycle");
        this.f6308e.f292782d = o4.a(abstractComposeView, lifecycle);
        abstractComposeView.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }
}
