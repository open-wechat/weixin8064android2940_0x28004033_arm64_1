package gv3;

import android.view.View;
import androidx.lifecycle.y;
import au3.n;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import mt3.a1;

/* loaded from: classes4.dex */
public final class i extends h {
    public i(h0 h0Var, View view, a1 a1Var, n nVar, int i16) {
        super("AdWxaGameGiftTagComponent", (y) h0Var.f292782d, view, i16, a1Var, nVar);
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean n(Object obj) {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        boolean z16 = (((snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adWeAppGameGiftTagInfo) == null || snsInfo.getAdXml().isHideGameGiftTag()) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        SnsMethodCalculate.markEndTimeMs("isComponentExist", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public boolean o(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        SnsInfo lastModel = (SnsInfo) obj;
        SnsInfo currentModel = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        o.g(lastModel, "lastModel");
        o.g(currentModel, "currentModel");
        boolean zM = x8.m(lastModel.getSnsId(), currentModel.getSnsId());
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        SnsMethodCalculate.markEndTimeMs("isSameContent", "com.tencent.mm.plugin.sns.ad.widget.adgamegift.AdWxaGameGiftTagLogic$bindAdWxaGameGiftTagComponent$1");
        return zM;
    }
}
