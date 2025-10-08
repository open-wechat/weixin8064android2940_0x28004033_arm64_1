package i53;

import android.view.animation.Animation;
import com.tencent.mm.plugin.media.view.download.MediaDownloadText;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaDownloadText f267127a;

    public b(MediaDownloadText mediaDownloadText) {
        this.f267127a = mediaDownloadText;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        o.g(animation, "animation");
        this.f267127a.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        o.g(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        o.g(animation, "animation");
    }
}
