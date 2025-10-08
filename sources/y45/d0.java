package y45;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class d0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveBottomSheetPanel f429814d;

    public d0(LiveBottomSheetPanel liveBottomSheetPanel) {
        this.f429814d = liveBottomSheetPanel;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        di5.a onShownListener = this.f429814d.getOnShownListener();
        if (onShownListener != null) {
        }
    }
}
