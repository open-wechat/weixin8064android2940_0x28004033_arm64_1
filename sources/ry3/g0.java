package ry3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import iv3.f4;
import iv3.q1;
import mt3.a1;

/* loaded from: classes4.dex */
public class g0 extends q1 {
    public g0(l0 l0Var, String str, androidx.lifecycle.y yVar, View view, AdSocialAttitudeView adSocialAttitudeView, AdAttitudePlayView adAttitudePlayView, int i16, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar) {
        super(str, yVar, view, adSocialAttitudeView, adAttitudePlayView, i16, a1Var, iVar);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        boolean z16 = f4.g(snsInfo) && q1.T(snsInfo) && !zx3.p.l(snsInfo);
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        boolean zM;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        if (snsInfo == null || snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
            zM = false;
        } else {
            zM = x8.m(snsInfo.getSnsId(), snsInfo2.getSnsId());
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$3");
        return zM;
    }
}
