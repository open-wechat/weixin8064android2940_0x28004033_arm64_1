package xf4;

import android.widget.FrameLayout;

/* loaded from: classes14.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423130d;

    public q0(s0 s0Var) {
        this.f423130d = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s0 s0Var = this.f423130d;
        FrameLayout frameLayout = s0Var.C;
        if (frameLayout != null) {
            s0Var.I = frameLayout.getBottom();
        } else {
            kotlin.jvm.internal.o.o("headerLayout");
            throw null;
        }
    }
}
