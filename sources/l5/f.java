package l5;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* loaded from: classes12.dex */
public class f implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ SwipeRefreshLayout f295806a;

    public f(SwipeRefreshLayout swipeRefreshLayout) {
        this.f295806a = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SwipeRefreshLayout swipeRefreshLayout = this.f295806a;
        if (!swipeRefreshLayout.f8037e) {
            swipeRefreshLayout.h();
            return;
        }
        swipeRefreshLayout.D.setAlpha(255);
        swipeRefreshLayout.D.start();
        if (swipeRefreshLayout.I) {
            swipeRefreshLayout.getClass();
        }
        swipeRefreshLayout.f8047r = swipeRefreshLayout.f8053x.getTop();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
