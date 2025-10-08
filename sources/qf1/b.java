package qf1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BizAudioPlayerDraggableLayout f336443d;

    /* renamed from: e */
    public final /* synthetic */ float f336444e;

    public b(BizAudioPlayerDraggableLayout bizAudioPlayerDraggableLayout, float f16) {
        this.f336443d = bizAudioPlayerDraggableLayout;
        this.f336444e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f336443d.i(this.f336444e, "settle");
    }
}
