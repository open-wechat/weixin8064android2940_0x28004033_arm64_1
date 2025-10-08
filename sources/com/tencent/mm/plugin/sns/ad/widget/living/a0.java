package com.tencent.mm.plugin.sns.ad.widget.living;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import mt3.a1;
import uq3.m0;

/* loaded from: classes4.dex */
public final class a0 extends z {
    public a0(kotlin.jvm.internal.h0 h0Var, View view, a1 a1Var, int i16) {
        super("AdNickNameLivingComponent", (androidx.lifecycle.y) h0Var.f292782d, view, i16, a1Var);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        ADXml adXml;
        m0 m0Var;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        boolean z16 = false;
        if (snsInfo != null && (adXml = snsInfo.getAdXml()) != null && (m0Var = adXml.adHeadLivingInfo) != null && m0Var.a() && adXml.adHeadStateInfo == null && adXml.headWeWorkProfileInfo == null && adXml.adLiveInfo == null) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        kotlin.jvm.internal.o.g(lastModel, "lastModel");
        kotlin.jvm.internal.o.g(currentModel, "currentModel");
        boolean zM = x8.m(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.living.AdNickNameLivingLogic$bindAdNickNameLivingComponent$1");
        return zM;
    }
}
