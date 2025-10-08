package m83;

import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;

/* loaded from: classes13.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f303499d;

    /* renamed from: e */
    public final /* synthetic */ String f303500e;

    public s(z zVar, String str) {
        this.f303499d = zVar;
        this.f303500e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        z zVar = this.f303499d;
        VoIPRenderTextureView voIPRenderTextureView = zVar.f303551c;
        if (voIPRenderTextureView == null || (viewPropertyAnimatorAnimate = voIPRenderTextureView.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (listener = duration.setListener(new q(zVar, this.f303500e))) == null) {
            return;
        }
        listener.withStartAction(new r(zVar));
    }
}
