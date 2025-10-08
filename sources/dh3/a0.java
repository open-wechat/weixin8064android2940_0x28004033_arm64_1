package dh3;

import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.radar.ui.RadarStateChooseView;

/* loaded from: classes4.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RadarStateChooseView f211513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(RadarStateChooseView radarStateChooseView) {
        super(0);
        this.f211513d = radarStateChooseView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f211513d.getContext(), R.anim.dj);
        animationLoadAnimation.setAnimationListener(new z());
        return animationLoadAnimation;
    }
}
