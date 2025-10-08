package sg3;

import android.view.View;
import android.view.animation.Animation;

/* loaded from: classes7.dex */
public class w implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ View f356047a;

    /* renamed from: b */
    public final /* synthetic */ y f356048b;

    public w(y yVar, View view) {
        this.f356048b = yVar;
        this.f356047a = view;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f356047a.startAnimation(this.f356048b.f356055h);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
