package q45;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e extends g {

    /* renamed from: c, reason: collision with root package name */
    public static final e f333115c = new e();

    public e() {
        super(0L, 1, null);
    }

    @Override // q45.g
    public Animator a(View view, int i16, int i17, h animParam) {
        o.g(view, "view");
        o.g(animParam, "animParam");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, i16);
        objectAnimatorOfFloat.setDuration(f333115c.f333118a);
        objectAnimatorOfFloat.setInterpolator(lw4.h.f301234a.c());
        return objectAnimatorOfFloat;
    }
}
