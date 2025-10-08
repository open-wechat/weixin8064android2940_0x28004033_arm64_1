package androidx.fragment.app;

import android.view.ViewGroup;
import android.view.animation.Animation;

/* loaded from: classes12.dex */
public class n0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f7084a;

    /* renamed from: b */
    public final /* synthetic */ Fragment f7085b;

    /* renamed from: c */
    public final /* synthetic */ p2 f7086c;

    /* renamed from: d */
    public final /* synthetic */ c4.h f7087d;

    public n0(ViewGroup viewGroup, Fragment fragment, p2 p2Var, c4.h hVar) {
        this.f7084a = viewGroup;
        this.f7085b = fragment;
        this.f7086c = p2Var;
        this.f7087d = hVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f7084a.post(new m0(this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
