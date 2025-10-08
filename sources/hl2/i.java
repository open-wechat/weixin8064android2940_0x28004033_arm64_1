package hl2;

import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class i implements PAGView.PAGViewListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PAGView f263167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderThanksButton f263168b;

    public i(PAGView pAGView, FinderThanksButton finderThanksButton) {
        this.f263167a = pAGView;
        this.f263168b = finderThanksButton;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationCancel(PAGView pAGView) {
        this.f263167a.setVisibility(8);
        FinderThanksButton finderThanksButton = this.f263168b;
        finderThanksButton.getThankStaticIcon().setVisibility(0);
        finderThanksButton.getThankTextView().setAlpha(1.0f);
        finderThanksButton.getThankTextView().invalidate();
        finderThanksButton.getThankTextView().requestLayout();
        finderThanksButton.C = false;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationEnd(PAGView pAGView) {
        this.f263167a.setVisibility(8);
        FinderThanksButton finderThanksButton = this.f263168b;
        finderThanksButton.getThankStaticIcon().setVisibility(0);
        finderThanksButton.getThankTextView().invalidate();
        finderThanksButton.getThankTextView().requestLayout();
        finderThanksButton.getThankTextView().animate().alpha(1.0f).setDuration(100L).start();
        finderThanksButton.C = false;
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationRepeat(PAGView pAGView) {
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationStart(PAGView pAGView) {
    }

    @Override // org.libpag.PAGView.PAGViewListener
    public void onAnimationUpdate(PAGView pAGView) {
    }
}
