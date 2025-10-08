package td1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class d implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDesktopContainerView f363633d;

    public d(AppBrandDesktopContainerView appBrandDesktopContainerView) {
        this.f363633d = appBrandDesktopContainerView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AppBrandDesktopContainerView appBrandDesktopContainerView = this.f363633d;
        appBrandDesktopContainerView.f85823m = false;
        m2.j("MicroMsg.AppBrandDesktopContainerView", "hideDesktopViewDirectly", null);
        appBrandDesktopContainerView.contentView.setVisibility(8);
        appBrandDesktopContainerView.f85818e.setVisibility(8);
        ((AppBrandDesktopView) appBrandDesktopContainerView.f85819f).k1(true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
