package he2;

import android.animation.ObjectAnimator;

/* loaded from: classes3.dex */
public final class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f260906d;

    public w0(x0 x0Var) {
        this.f260906d = x0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((ObjectAnimator) ((oh5.n) this.f260906d.f260918h).getValue()).start();
    }
}
