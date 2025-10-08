package y45;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class c0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveBottomSheetPanel f429794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f429795e;

    public c0(LiveBottomSheetPanel liveBottomSheetPanel, di5.a aVar) {
        this.f429794d = liveBottomSheetPanel;
        this.f429795e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        di5.l onVisibilityListener;
        kotlin.jvm.internal.o.g(animation, "animation");
        LiveBottomSheetPanel liveBottomSheetPanel = this.f429794d;
        boolean z16 = liveBottomSheetPanel.isShowing;
        liveBottomSheetPanel.setShowing(false);
        if (z16 && (onVisibilityListener = liveBottomSheetPanel.getOnVisibilityListener()) != null) {
            onVisibilityListener.invoke(Boolean.FALSE);
        }
        liveBottomSheetPanel.e(liveBottomSheetPanel.getTranslationY(), false, false);
        di5.a aVar = this.f429795e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
