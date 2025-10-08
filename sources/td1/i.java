package td1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopDragView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class i implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandDesktopDragView f363650d;

    public i(AppBrandDesktopDragView appBrandDesktopDragView) {
        this.f363650d = appBrandDesktopDragView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        AppBrandDesktopDragView appBrandDesktopDragView = this.f363650d;
        appBrandDesktopDragView.getClass();
        m2.j("MicroMsg.DragFeatureView", "enableScroll %b", Boolean.TRUE);
        appBrandDesktopDragView.f85871z = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
