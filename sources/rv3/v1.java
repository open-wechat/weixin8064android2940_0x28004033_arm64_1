package rv3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes4.dex */
public final class v1 implements s65.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdInteractionTagView f350216a;

    public v1(SnsAdInteractionTagView snsAdInteractionTagView) {
        this.f350216a = snsAdInteractionTagView;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGFlushListener$1");
        SnsAdInteractionTagView snsAdInteractionTagView = this.f350216a;
        if (snsAdInteractionTagView.getMPAGThumb() != null) {
            ImageView mPAGThumb = snsAdInteractionTagView.getMPAGThumb();
            boolean z16 = false;
            if (mPAGThumb != null && mPAGThumb.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                m2.j("SnsAdInteractionTagView", "mThumbIv need to be gone", null);
                MMPAGView mPAGView = snsAdInteractionTagView.getMPAGView();
                if (mPAGView != null) {
                    mPAGView.j(this);
                }
                ImageView mPAGThumb2 = snsAdInteractionTagView.getMPAGThumb();
                if (mPAGThumb2 != null) {
                    mPAGThumb2.clearAnimation();
                }
                ImageView mPAGThumb3 = snsAdInteractionTagView.getMPAGThumb();
                if (mPAGThumb3 != null) {
                    mPAGThumb3.setVisibility(8);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.SnsAdInteractionTagView$mPAGFlushListener$1");
    }
}
