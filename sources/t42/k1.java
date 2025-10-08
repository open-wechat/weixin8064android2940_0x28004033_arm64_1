package t42;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class k1 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f361040d;

    public k1(di5.a aVar) {
        this.f361040d = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        di5.a aVar = this.f361040d;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
