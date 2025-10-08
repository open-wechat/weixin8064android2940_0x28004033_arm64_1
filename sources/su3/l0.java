package su3;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.u1;

/* loaded from: classes4.dex */
public final class l0 implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f359115a;

    public l0(s0 s0Var) {
        this.f359115a = s0Var;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagFlushListener$1");
        s0 s0Var = this.f359115a;
        if (s0.d(s0Var) != null) {
            ImageView imageViewD = s0.d(s0Var);
            boolean z16 = false;
            if (imageViewD != null && imageViewD.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                m2.j("SlideFullCardBreakFrameUICtrl", "mThumbIv need to be gone", null);
                SnsMethodCalculate.markStartTimeMs("access$getMPagView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
                MMPAGView mMPAGView = s0Var.f359146o;
                SnsMethodCalculate.markEndTimeMs("access$getMPagView$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
                if (mMPAGView != null) {
                    mMPAGView.j(this);
                }
                ImageView imageViewD2 = s0.d(s0Var);
                if (imageViewD2 != null) {
                    imageViewD2.clearAnimation();
                }
                ImageView imageViewD3 = s0.d(s0Var);
                if (imageViewD3 != null) {
                    imageViewD3.setVisibility(8);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl$mPagFlushListener$1");
    }
}
