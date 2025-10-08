package x65;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class b implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ c f421151a;

    public b(c cVar) {
        this.f421151a = cVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f421151a.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
