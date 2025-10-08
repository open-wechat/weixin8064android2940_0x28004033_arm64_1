package dh3;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarStateView;

/* loaded from: classes6.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RadarStateView f211527d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(RadarStateView radarStateView) {
        super(0);
        this.f211527d = radarStateView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f211527d.getContext(), R.anim.dl);
        animationLoadAnimation.setAnimationListener(new d0());
        return animationLoadAnimation;
    }
}
