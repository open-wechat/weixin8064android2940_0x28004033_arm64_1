package h93;

import android.animation.Animator;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c extends k75.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f260159d;

    public c(e eVar) {
        this.f260159d = eVar;
    }

    @Override // k75.a, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f260159d.a();
    }
}
