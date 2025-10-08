package m83;

import android.animation.Animator;
import android.content.Context;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import r53.i3;

/* loaded from: classes13.dex */
public final class t implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f303503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f303504e;

    public t(z zVar, String str) {
        this.f303503d = zVar;
        this.f303504e = str;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        z zVar = this.f303503d;
        ImageView imageView = zVar.f303552d;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        zVar.f303562n = false;
        VoIPRenderTextureView voIPRenderTextureView = zVar.f303551c;
        if (voIPRenderTextureView != null) {
            voIPRenderTextureView.setAlpha(1.0f);
        }
        VoIPRenderTextureView voIPRenderTextureView2 = zVar.f303551c;
        if (voIPRenderTextureView2 == null) {
            return;
        }
        voIPRenderTextureView2.setVisibility(0);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        z zVar = this.f303503d;
        RelativeLayout relativeLayout = zVar.f303549a;
        StringBuilder sb6 = new StringBuilder();
        Context context = zVar.f303558j;
        sb6.append(context != null ? context.getString(R.string.b6r) : null);
        sb6.append(',');
        sb6.append(((u1) ((i3) rg0.j1.s(i3.class))).fa().n(this.f303504e, true).S0());
        relativeLayout.setContentDescription(sb6.toString());
    }
}
