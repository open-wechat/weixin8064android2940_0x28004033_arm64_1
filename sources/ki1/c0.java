package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.ball.view.FloatBallAudioWaveView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class c0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FloatBallAudioWaveView f289697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f289698e;

    public c0(FloatBallAudioWaveView floatBallAudioWaveView, d0 d0Var) {
        this.f289697d = floatBallAudioWaveView;
        this.f289698e = d0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FloatBallAudioWaveView floatBallAudioWaveView = this.f289697d;
        if (floatBallAudioWaveView.f88035h) {
            ((ArrayList) floatBallAudioWaveView.f88036i).remove(this.f289698e);
        }
    }
}
