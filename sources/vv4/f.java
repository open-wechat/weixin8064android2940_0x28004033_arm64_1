package vv4;

import android.animation.ValueAnimator;
import com.tencent.mm.transvoice.ui.SoundWaveView;

/* loaded from: classes7.dex */
public class f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f386984d;

    /* renamed from: e */
    public final /* synthetic */ SoundWaveView f386985e;

    public f(SoundWaveView soundWaveView, int i16) {
        this.f386985e = soundWaveView;
        this.f386984d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SoundWaveView soundWaveView = this.f386985e;
        soundWaveView.f184850g.set(this.f386984d, (Integer) valueAnimator.getAnimatedValue());
        soundWaveView.invalidate();
    }
}
