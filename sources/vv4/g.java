package vv4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class g implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ int f386986d;

    /* renamed from: e */
    public final /* synthetic */ SoundWaveView f386987e;

    public g(SoundWaveView soundWaveView, int i16) {
        this.f386987e = soundWaveView;
        this.f386986d = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SoundWaveView soundWaveView = this.f386987e;
        if (i.WAITING == soundWaveView.f184848e) {
            if (this.f386986d == soundWaveView.f184851h.size() - 1 && soundWaveView.isShown()) {
                Iterator it = soundWaveView.f184851h.iterator();
                while (it.hasNext()) {
                    ((AnimatorSet) it.next()).start();
                }
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
