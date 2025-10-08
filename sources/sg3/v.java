package sg3;

import android.view.View;
import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class v implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ View f356045a;

    /* renamed from: b */
    public final /* synthetic */ y f356046b;

    public v(y yVar, View view) {
        this.f356046b = yVar;
        this.f356045a = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f356045a.startAnimation(this.f356046b.f356054g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
