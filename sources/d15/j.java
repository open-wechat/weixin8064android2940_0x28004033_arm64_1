package d15;

import android.view.View;
import android.view.ViewPropertyAnimator;

/* loaded from: classes9.dex */
public final class j implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f207506d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f207507e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f207508f;

    public j(View view, View view2, v vVar) {
        this.f207506d = view;
        this.f207507e = view2;
        this.f207508f = vVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f207506d.removeOnAttachStateChangeListener(this);
        View view2 = this.f207507e;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
        v vVar = this.f207508f;
        viewPropertyAnimatorAnimate2.setInterpolator(vVar.f207550a.f207497s).setDuration(vVar.f207550a.f207494p).alpha(vVar.f207550a.f207479a == b.f207473d ? 1.0f : 0.0f).start();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
