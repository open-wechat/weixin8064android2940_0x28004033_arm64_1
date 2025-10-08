package f03;

import android.view.animation.Animation;

/* loaded from: classes3.dex */
public final class j implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f224837a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f224838b;

    public j(e eVar, di5.a aVar) {
        this.f224837a = eVar;
        this.f224838b = aVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        e eVar = this.f224837a;
        if (kotlin.jvm.internal.o.b(eVar.f224811b, animation)) {
            eVar.f224810a = false;
            eVar.f224813d = false;
            eVar.f224811b = null;
            di5.a aVar = this.f224838b;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
