package com.tencent.mm.plugin.sns.ui.item;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudeAttractView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdAttitudePlayView;
import com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.sdk.platformtools.x8;
import iv3.d4;
import iv3.f4;

/* loaded from: classes4.dex */
public class y extends d4 {
    public y(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew, String str, androidx.lifecycle.y yVar, View view, View view2, View view3, AdSocialAttitudeView adSocialAttitudeView, AdAttitudePlayView adAttitudePlayView, AdAttitudeAttractView adAttitudeAttractView, int i16, int i17, mt3.a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, pp ppVar, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        super(str, yVar, view, view2, view3, adSocialAttitudeView, adAttitudePlayView, adAttitudeAttractView, i16, i17, a1Var, iVar, ppVar, baseViewHolder);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        boolean z16 = f4.g(snsInfo) && zx3.p.l(snsInfo);
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        boolean zM;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        if (snsInfo == null || snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
            zM = false;
        } else {
            zM = x8.m(snsInfo.getSnsId(), snsInfo2.getSnsId());
            SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        }
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$3");
        return zM;
    }
}
