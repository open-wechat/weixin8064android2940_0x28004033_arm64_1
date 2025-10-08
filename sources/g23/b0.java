package g23;

import android.animation.ObjectAnimator;

/* loaded from: classes7.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c0 f235163d;

    public b0(c0 c0Var) {
        this.f235163d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f235163d.G3(), "translationY", -is4.a.b(r0.getContext(), 6), 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.addListener(new a0());
        objectAnimatorOfFloat.start();
    }
}
