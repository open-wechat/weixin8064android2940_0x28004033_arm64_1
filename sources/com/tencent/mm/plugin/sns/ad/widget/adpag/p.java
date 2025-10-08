package com.tencent.mm.plugin.sns.ad.widget.adpag;

import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import s65.u1;

/* loaded from: classes4.dex */
public final class p implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f153587a;

    public p(y yVar) {
        this.f153587a = yVar;
    }

    @Override // s65.u1
    public void onFlush() {
        SnsMethodCalculate.markStartTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGFlushListener$1");
        y yVar = this.f153587a;
        if (y.z(yVar) != null) {
            ImageView imageViewZ = y.z(yVar);
            boolean z16 = false;
            if (imageViewZ != null && imageViewZ.getVisibility() == 0) {
                z16 = true;
            }
            if (z16) {
                m2.j(yVar.j(), "mThumbIv need to be gone", null);
                yVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                MMPAGView mMPAGView = yVar.f153606w;
                SnsMethodCalculate.markEndTimeMs("getMPAGView", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent");
                if (mMPAGView != null) {
                    mMPAGView.j(this);
                }
                ImageView imageViewZ2 = y.z(yVar);
                if (imageViewZ2 != null) {
                    imageViewZ2.clearAnimation();
                }
                ImageView imageViewZ3 = y.z(yVar);
                if (imageViewZ3 != null) {
                    imageViewZ3.setVisibility(8);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFlush", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$mPAGFlushListener$1");
    }
}
