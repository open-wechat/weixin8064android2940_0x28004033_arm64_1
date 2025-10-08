package s65;

import android.view.View;

/* loaded from: classes14.dex */
public final class s0 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f352625d;

    public s0(b1 b1Var) {
        this.f352625d = b1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        b1 b1Var = this.f352625d;
        if (kotlin.jvm.internal.o.b(b1Var.f352350a, v16)) {
            b1Var.f352359j = false;
            a1.a(v16.hashCode(), b1Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        if (kotlin.jvm.internal.o.b(this.f352625d.f352350a, v16)) {
            b1 b1VarB = a1.b(v16);
            if (b1VarB != null) {
                b1VarB.f352359j = true;
            }
            b1 b1VarC = a1.c(v16);
            if (b1VarC != null) {
                b1VarC.f352359j = true;
            }
        }
    }
}
