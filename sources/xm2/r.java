package xm2;

import android.animation.ValueAnimator;
import android.content.Context;
import com.tencent.mm.plugin.finder.video.FinderAudioVolumeController;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;

/* loaded from: classes9.dex */
public final class r implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioVolumeController f425140d;

    /* renamed from: e */
    public final /* synthetic */ float f425141e;

    /* renamed from: f */
    public final /* synthetic */ Context f425142f;

    public r(FinderAudioVolumeController finderAudioVolumeController, float f16, Context context) {
        this.f425140d = finderAudioVolumeController;
        this.f425141e = f16;
        this.f425142f = context;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FinderAudioVolumeController finderAudioVolumeController = this.f425140d;
        finderAudioVolumeController.f122721m = fFloatValue;
        float f16 = finderAudioVolumeController.f122721m;
        float f17 = finderAudioVolumeController.f122727s;
        float f18 = (f16 - f17) / (1.0f - f17);
        float f19 = this.f425141e;
        finderAudioVolumeController.f122720i = (float) (f19 * Math.pow(1.0d / f19, f18));
        float f26 = finderAudioVolumeController.f122724p;
        finderAudioVolumeController.f122722n = String.valueOf(finderAudioVolumeController.I3(f26 + ((finderAudioVolumeController.f122726r - f26) * f18)));
        finderAudioVolumeController.J3(finderAudioVolumeController.f122722n, finderAudioVolumeController.f122726r);
        com.tencent.mm.sdk.platformtools.m2.j("FinderAudioVolumeController", "animateChangeVolume curVolumeUpdateValue:" + finderAudioVolumeController.f122721m + " updatePercent:" + f18 + " curPlayerGainPercent:" + finderAudioVolumeController.f122720i + " curScaleGainStr:" + finderAudioVolumeController.f122722n + ' ', null);
        o9 o9VarF3 = ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(pp2.f5.class).c(ia0.class))).F3(this.f425142f);
        FinderThumbPlayerProxy finderThumbPlayerProxy = o9VarF3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF3 : null;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setVolume(finderAudioVolumeController.f122720i);
        }
    }
}
