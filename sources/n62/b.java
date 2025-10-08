package n62;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ h f309146d;

    public b(h hVar) {
        this.f309146d = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        super.onAnimationEnd(animation);
        h hVar = this.f309146d;
        hVar.f309162p.n();
        hVar.f309162p.setVisibility(8);
    }
}
