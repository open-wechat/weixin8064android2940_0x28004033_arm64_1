package ea;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class g extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ int f219924d;

    /* renamed from: e */
    public final /* synthetic */ h f219925e;

    public g(h hVar, int i16) {
        this.f219925e = hVar;
        this.f219924d = i16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i16 = this.f219924d;
        h hVar = this.f219925e;
        hVar.f219929g = i16;
        hVar.f219930h = 0.0f;
    }
}
