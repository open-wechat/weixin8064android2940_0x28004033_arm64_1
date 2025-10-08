package iw4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class i extends AnimatorListenerAdapter {

    /* renamed from: d */
    public boolean f274844d;

    /* renamed from: e */
    public final /* synthetic */ l f274845e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f274846f;

    public i(l lVar, di5.a aVar) {
        this.f274845e = lVar;
        this.f274846f = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        this.f274844d = true;
        super.onAnimationCancel(animation);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        l lVar = this.f274845e;
        f fVar = lVar.f274858k;
        if (fVar != null) {
            ((com.tencent.mm.ui.chatting.adapter.k) fVar).Q0(lVar.hashCode(), false, this.f274844d);
        }
        di5.a aVar = this.f274846f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
        l lVar = this.f274845e;
        f fVar = lVar.f274858k;
        if (fVar != null) {
            ((com.tencent.mm.ui.chatting.adapter.k) fVar).Q0(lVar.hashCode(), true, this.f274844d);
        }
    }
}
