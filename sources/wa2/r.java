package wa2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class r extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f390180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f390181e;

    public r(di5.a aVar, w wVar) {
        this.f390180d = aVar;
        this.f390181e = wVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        di5.a aVar = this.f390180d;
        if (aVar != null) {
            aVar.invoke();
        }
        this.f390181e.c().b(8);
    }
}
