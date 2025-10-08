package qf1;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ BizAudioPlayerDraggableLayout f336456d;

    public d(BizAudioPlayerDraggableLayout bizAudioPlayerDraggableLayout) {
        this.f336456d = bizAudioPlayerDraggableLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        BizAudioPlayerDraggableLayout bizAudioPlayerDraggableLayout = this.f336456d;
        bizAudioPlayerDraggableLayout.i(bizAudioPlayerDraggableLayout.getTranslation(), "settle");
    }
}
