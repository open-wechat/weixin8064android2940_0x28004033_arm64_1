package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* loaded from: classes12.dex */
public class g implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6992a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6993b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f6994c;

    public g(p pVar, ViewGroup viewGroup, View view, m mVar) {
        this.f6992a = viewGroup;
        this.f6993b = view;
        this.f6994c = mVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f6992a.post(new f(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
