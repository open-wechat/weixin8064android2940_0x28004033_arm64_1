package po2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class s extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ int f329232d;

    /* renamed from: e */
    public final /* synthetic */ t f329233e;

    public s(t tVar, int i16) {
        this.f329233e = tVar;
        this.f329232d = i16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i16 = this.f329232d;
        t tVar = this.f329233e;
        tVar.f329237g = i16;
        tVar.f329238h = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator, boolean z16) {
    }
}
