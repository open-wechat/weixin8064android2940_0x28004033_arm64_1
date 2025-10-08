package dh3;

import android.view.animation.Animation;
import com.tencent.mm.plugin.radar.ui.RadarStateView;

/* loaded from: classes6.dex */
public final class b0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarStateView f211518a;

    public b0(RadarStateView radarStateView) {
        this.f211518a = radarStateView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = RadarStateView.f145795m;
        RadarStateView radarStateView = this.f211518a;
        radarStateView.getClass();
        radarStateView.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
