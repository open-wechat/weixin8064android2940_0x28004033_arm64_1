package dh3;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarTipsView;

/* loaded from: classes12.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RadarTipsView f211540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(RadarTipsView radarTipsView) {
        super(0);
        this.f211540d = radarTipsView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        RadarTipsView radarTipsView = this.f211540d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(radarTipsView.getContext(), R.anim.dn);
        animationLoadAnimation.setAnimationListener(new j0(radarTipsView));
        return animationLoadAnimation;
    }
}
