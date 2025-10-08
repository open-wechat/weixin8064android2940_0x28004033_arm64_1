package bb3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.mv.ui.MusicMvMakerUI;

/* loaded from: classes6.dex */
public final class n extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ MusicMvMakerUI f14040d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f14041e;

    public n(MusicMvMakerUI musicMvMakerUI, di5.a aVar) {
        this.f14040d = musicMvMakerUI;
        this.f14041e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = MusicMvMakerUI.f142053v;
        MusicMvMakerUI musicMvMakerUI = this.f14040d;
        musicMvMakerUI.P6().animate().alpha(0.0f).setDuration(200L).withEndAction(new m(musicMvMakerUI)).start();
        di5.a aVar = this.f14041e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
