package n75;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ f f309345d;

    public d(f fVar) {
        this.f309345d = fVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        a aVar;
        m75.b bVar;
        m75.b bVar2;
        o.g(animation, "animation");
        if (animation.getDuration() == 0) {
            return;
        }
        f fVar = this.f309345d;
        fVar.f309351e = null;
        g75.b bVar3 = fVar.f309349c;
        if (bVar3 == null) {
            o.o("cValues");
            throw null;
        }
        if (bVar3.f236617b == 0 && (bVar = (aVar = fVar.f309348b).f309330b) != (bVar2 = m75.b.f303037p) && !bVar.f303051g && !bVar.f303050f) {
            aVar.c(bVar2);
            return;
        }
        a aVar2 = fVar.f309348b;
        m75.b bVar4 = aVar2.f309330b;
        if (bVar4 != aVar2.f309331c) {
            aVar2.d(bVar4);
        }
    }
}
