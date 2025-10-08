package y45;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class f0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveBottomSheetPanel f429825d;

    public f0(LiveBottomSheetPanel liveBottomSheetPanel) {
        this.f429825d = liveBottomSheetPanel;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        LiveBottomSheetPanel liveBottomSheetPanel = this.f429825d;
        liveBottomSheetPanel.e(liveBottomSheetPanel.getTranslationY(), true, false);
        di5.a onShownListener = liveBottomSheetPanel.getOnShownListener();
        if (onShownListener != null) {
        }
    }
}
