package rr3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RandomPickCardView f348775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(RandomPickCardView randomPickCardView) {
        super(0);
        this.f348775d = randomPickCardView;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$isFromPreviewMode$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$isFromPreviewMode$2");
        Context context = this.f348775d.getContext();
        Boolean boolValueOf = null;
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = context instanceof SnsAdNativeLandingPagesUI ? (SnsAdNativeLandingPagesUI) context : null;
        if (snsAdNativeLandingPagesUI != null) {
            SnsMethodCalculate.markStartTimeMs("isFromPreviewMode", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            boolean z16 = snsAdNativeLandingPagesUI.f156952J == 26;
            SnsMethodCalculate.markEndTimeMs("isFromPreviewMode", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            boolValueOf = Boolean.valueOf(z16);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$isFromPreviewMode$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$isFromPreviewMode$2");
        return boolValueOf;
    }
}
