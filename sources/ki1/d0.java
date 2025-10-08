package ki1;

import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.plugin.ball.view.FloatBallAudioWaveView;

/* loaded from: classes12.dex */
public final class d0 {

    /* renamed from: a */
    public final ObjectAnimator f289704a;

    public d0(FloatBallAudioWaveView floatBallAudioWaveView, boolean z16) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "percent", 0.1f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setDuration(floatBallAudioWaveView.f88034g);
        objectAnimatorOfFloat.addListener(new c0(floatBallAudioWaveView, this));
        this.f289704a = objectAnimatorOfFloat;
        if (z16) {
            objectAnimatorOfFloat.start();
        }
    }
}
