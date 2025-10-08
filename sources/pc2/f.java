package pc2;

import android.animation.Animator;
import kotlin.jvm.internal.o;
import y62.er;

/* loaded from: classes9.dex */
public final class f extends z72.a {
    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        String str = er.V;
        di5.a aVar = er.f430553q1;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
