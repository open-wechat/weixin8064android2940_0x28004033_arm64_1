package dh3;

import android.view.animation.Animation;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;

/* loaded from: classes12.dex */
public final class n implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ RadarMemberView f211545a;

    public n(RadarMemberView radarMemberView) {
        this.f211545a = radarMemberView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = RadarMemberView.B;
        this.f211545a.f145773x.sendEmptyMessage(0);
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
