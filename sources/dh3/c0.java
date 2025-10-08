package dh3;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarStateView;

/* loaded from: classes6.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RadarStateView f211522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(RadarStateView radarStateView) {
        super(0);
        this.f211522d = radarStateView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        RadarStateView radarStateView = this.f211522d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(radarStateView.getContext(), R.anim.dk);
        animationLoadAnimation.setAnimationListener(new b0(radarStateView));
        return animationLoadAnimation;
    }
}
