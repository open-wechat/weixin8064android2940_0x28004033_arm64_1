package cb1;

import android.animation.Animator;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;

/* loaded from: classes8.dex */
public final class f0 extends com.tencent.mm.plugin.appbrand.widget.halfscreen.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseAppBrandSingleCloseCapsuleBar f21527d;

    public f0(BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBar) {
        this.f21527d = baseAppBrandSingleCloseCapsuleBar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f21527d.f81459e = false;
    }
}
