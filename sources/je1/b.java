package je1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.appbrand.widget.music.MusicSeekBar;

/* loaded from: classes9.dex */
public class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ MusicSeekBar f279567d;

    public b(MusicSeekBar musicSeekBar) {
        this.f279567d = musicSeekBar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        MusicSeekBar musicSeekBar = this.f279567d;
        d dVar = musicSeekBar.f86505n;
        dVar.f279571d = fFloatValue;
        dVar.invalidateSelf();
        musicSeekBar.f86501g.setThumb(musicSeekBar.f86505n);
    }
}
