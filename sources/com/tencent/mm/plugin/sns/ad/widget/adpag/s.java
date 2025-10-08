package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f153590d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar) {
        super(0);
        this.f153590d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPagThumb$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPagThumb$2");
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        AdFrameLayout adFrameLayoutC = this.f153590d.C();
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAdBreakContainer", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
        ImageView imageView = adFrameLayoutC != null ? (ImageView) adFrameLayoutC.findViewById(R.id.rag) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPagThumb$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPagThumb$2");
        return imageView;
    }
}
