package y45;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class e0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveBottomSheetPanel f429818d;

    public e0(LiveBottomSheetPanel liveBottomSheetPanel) {
        this.f429818d = liveBottomSheetPanel;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        LiveBottomSheetPanel liveBottomSheetPanel = this.f429818d;
        liveBottomSheetPanel.e(liveBottomSheetPanel.getTranslationY(), true, false);
    }
}
