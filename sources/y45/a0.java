package y45;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class a0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveBottomSheetPanel f429766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f429767e;

    public a0(LiveBottomSheetPanel liveBottomSheetPanel, di5.a aVar) {
        this.f429766d = liveBottomSheetPanel;
        this.f429767e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        di5.l onVisibilityListener;
        kotlin.jvm.internal.o.g(animation, "animation");
        LiveBottomSheetPanel liveBottomSheetPanel = this.f429766d;
        boolean z16 = liveBottomSheetPanel.isShowing;
        liveBottomSheetPanel.setShowing(false);
        if (z16 && (onVisibilityListener = liveBottomSheetPanel.getOnVisibilityListener()) != null) {
            onVisibilityListener.invoke(Boolean.FALSE);
        }
        di5.a aVar = this.f429767e;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
