package d94;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TingPlayerDraggableLayout f209293d;

    public j(TingPlayerDraggableLayout tingPlayerDraggableLayout) {
        this.f209293d = tingPlayerDraggableLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        TingPlayerDraggableLayout tingPlayerDraggableLayout = this.f209293d;
        tingPlayerDraggableLayout.i(tingPlayerDraggableLayout.getTranslation(), "settle");
    }
}
