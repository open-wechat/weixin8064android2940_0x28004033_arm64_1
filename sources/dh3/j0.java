package dh3;

import android.view.animation.Animation;
import com.tencent.mm.plugin.radar.ui.RadarTipsView;

/* loaded from: classes12.dex */
public final class j0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RadarTipsView f211538a;

    public j0(RadarTipsView radarTipsView) {
        this.f211538a = radarTipsView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        RadarTipsView radarTipsView = this.f211538a;
        if (radarTipsView.f145814r) {
            return;
        }
        radarTipsView.f145803d.sendEmptyMessage(0);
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
