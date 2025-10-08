package androidx.fragment.app;

import android.view.View;

/* loaded from: classes12.dex */
public class l0 implements c4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f7054a;

    public l0(Fragment fragment) {
        this.f7054a = fragment;
    }

    @Override // c4.g
    public void onCancel() {
        Fragment fragment = this.f7054a;
        if (fragment.getAnimatingAway() != null) {
            View animatingAway = fragment.getAnimatingAway();
            fragment.setAnimatingAway(null);
            animatingAway.clearAnimation();
        }
        fragment.setAnimator(null);
    }
}
