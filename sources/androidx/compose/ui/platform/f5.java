package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes4.dex */
public final class f5 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f6244d;

    public f5(kotlinx.coroutines.q2 q2Var) {
        this.f6244d = q2Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        v16.removeOnAttachStateChangeListener(this);
        kotlinx.coroutines.o2.a(this.f6244d, null, 1, null);
    }
}
