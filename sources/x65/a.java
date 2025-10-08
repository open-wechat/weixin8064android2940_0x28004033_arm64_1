package x65;

import android.view.animation.Animation;

/* loaded from: classes13.dex */
public class a implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ c f421150a;

    public a(c cVar) {
        this.f421150a = cVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f421150a.setVisibility(0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
