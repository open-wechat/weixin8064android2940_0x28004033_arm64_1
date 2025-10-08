package d94;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.ting.view.TingPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TingPlayerDraggableLayout f209280d;

    /* renamed from: e */
    public final /* synthetic */ float f209281e;

    public h(TingPlayerDraggableLayout tingPlayerDraggableLayout, float f16) {
        this.f209280d = tingPlayerDraggableLayout;
        this.f209281e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f209280d.i(this.f209281e, "settle");
    }
}
