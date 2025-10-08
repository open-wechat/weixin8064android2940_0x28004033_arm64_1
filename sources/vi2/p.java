package vi2;

import android.view.animation.Animation;

/* loaded from: classes2.dex */
public final class p implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f382331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f382332b;

    public p(r rVar, int i16) {
        this.f382331a = rVar;
        this.f382332b = i16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        r rVar = this.f382331a;
        rVar.f382367c = this.f382332b;
        di5.a aVar = rVar.f382366b;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
