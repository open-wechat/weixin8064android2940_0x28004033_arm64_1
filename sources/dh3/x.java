package dh3;

import android.view.animation.Animation;
import com.tencent.mm.plugin.radar.ui.RadarStateChooseView;

/* loaded from: classes4.dex */
public final class x implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarStateChooseView f211588a;

    public x(RadarStateChooseView radarStateChooseView) {
        this.f211588a = radarStateChooseView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = RadarStateChooseView.f145790h;
        RadarStateChooseView radarStateChooseView = this.f211588a;
        radarStateChooseView.getClass();
        radarStateChooseView.setVisibility(8);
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
