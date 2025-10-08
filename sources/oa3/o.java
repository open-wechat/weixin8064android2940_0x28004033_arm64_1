package oa3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.music.ui.view.MusicPlayerLyricView;

/* loaded from: classes12.dex */
public class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicPlayerLyricView f317537d;

    public o(MusicPlayerLyricView musicPlayerLyricView) {
        this.f317537d = musicPlayerLyricView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MusicPlayerLyricView musicPlayerLyricView = this.f317537d;
        musicPlayerLyricView.D = fFloatValue;
        musicPlayerLyricView.invalidate();
    }
}
