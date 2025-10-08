package d82;

import android.animation.Animator;
import com.tencent.mm.live.core.view.LiveVideoView;
import xh0.w;

/* loaded from: classes13.dex */
public final class q extends z72.a {

    /* renamed from: d */
    public final /* synthetic */ s f209010d;

    /* renamed from: e */
    public final /* synthetic */ LiveVideoView f209011e;

    public q(s sVar, LiveVideoView liveVideoView) {
        this.f209010d = sVar;
        this.f209011e = liveVideoView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        w wVar = this.f209010d.b().f432761h;
        if (wVar != null) {
            w.L(wVar, this.f209011e, null, 2, null);
        }
    }
}
