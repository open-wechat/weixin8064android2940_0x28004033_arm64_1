package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes12.dex */
public final class i5 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f6276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.a4 f6277e;

    public i5(View view, j1.a4 a4Var) {
        this.f6276d = view;
        this.f6277e = a4Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f6276d.removeOnAttachStateChangeListener(this);
        this.f6277e.r();
    }
}
