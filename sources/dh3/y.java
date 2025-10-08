package dh3;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarStateChooseView;

/* loaded from: classes4.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RadarStateChooseView f211590d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(RadarStateChooseView radarStateChooseView) {
        super(0);
        this.f211590d = radarStateChooseView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        RadarStateChooseView radarStateChooseView = this.f211590d;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(radarStateChooseView.getContext(), R.anim.di);
        animationLoadAnimation.setAnimationListener(new x(radarStateChooseView));
        return animationLoadAnimation;
    }
}
