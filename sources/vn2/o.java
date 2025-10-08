package vn2;

import android.animation.ObjectAnimator;
import android.widget.HorizontalScrollView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LivePkCritAnounceView f385064d;

    public o(LivePkCritAnounceView livePkCritAnounceView) {
        this.f385064d = livePkCritAnounceView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LivePkCritAnounceView livePkCritAnounceView = this.f385064d;
        int width = livePkCritAnounceView.getAnnounceContentTxtViewRoot().getWidth();
        ObjectAnimator objectAnimator = livePkCritAnounceView.f123969q;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        HorizontalScrollView announceContentScrollView = livePkCritAnounceView.getAnnounceContentScrollView();
        int[] iArr = new int[2];
        iArr[0] = 0;
        int width2 = width - livePkCritAnounceView.getAnnounceContentScrollView().getWidth();
        iArr[1] = width2 >= 0 ? width2 : 0;
        livePkCritAnounceView.f123969q = ObjectAnimator.ofInt(announceContentScrollView, "scrollX", iArr);
        ObjectAnimator objectAnimator2 = livePkCritAnounceView.f123969q;
        if (objectAnimator2 != null) {
            objectAnimator2.setDuration(5000L);
        }
        ObjectAnimator objectAnimator3 = livePkCritAnounceView.f123969q;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }
}
