package dh3;

import android.view.animation.Animation;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;

/* loaded from: classes12.dex */
public final class g implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ RadarMemberView f211530a;

    public g(RadarMemberView radarMemberView) {
        this.f211530a = radarMemberView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = RadarMemberView.B;
        RadarMemberView radarMemberView = this.f211530a;
        radarMemberView.f145769t = false;
        radarMemberView.f145773x.sendEmptyMessage(1);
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
