package l5;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes12.dex */
public class j implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ SwipeRefreshLayout f295812a;

    public j(SwipeRefreshLayout swipeRefreshLayout) {
        this.f295812a = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SwipeRefreshLayout swipeRefreshLayout = this.f295812a;
        swipeRefreshLayout.getClass();
        h hVar = new h(swipeRefreshLayout);
        swipeRefreshLayout.F = hVar;
        hVar.setDuration(150L);
        a aVar = swipeRefreshLayout.f8053x;
        aVar.f295771d = null;
        aVar.clearAnimation();
        swipeRefreshLayout.f8053x.startAnimation(swipeRefreshLayout.F);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
