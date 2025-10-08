package m83;

import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;

/* loaded from: classes13.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f303506d;

    public u(z zVar) {
        this.f303506d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        z zVar = this.f303506d;
        VoIPRenderTextureView voIPRenderTextureView = zVar.f303551c;
        if (voIPRenderTextureView != null) {
            voIPRenderTextureView.setAlpha(0.0f);
        }
        VoIPRenderTextureView voIPRenderTextureView2 = zVar.f303551c;
        if (voIPRenderTextureView2 == null || (viewPropertyAnimatorAnimate = voIPRenderTextureView2.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null) {
            return;
        }
        duration.start();
    }
}
