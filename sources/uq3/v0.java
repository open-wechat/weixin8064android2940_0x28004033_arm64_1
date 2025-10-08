package uq3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes4.dex */
public final class v0 {
    public v0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(SnsInfo snsInfo) {
        List listC;
        SnsMethodCalculate.markStartTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
            return false;
        }
        x0 x0Var = snsInfo.getAdXml().adSliderFullCardInfo;
        if (x0Var == null) {
            SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isSupportOverSlideJump", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        boolean z16 = x0Var.overSlideJumpInfo != null;
        SnsMethodCalculate.markEndTimeMs("isSupportOverSlideJump", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        if (!z16) {
            m2.s("AdSlideItemProductInfo", "isAdSlideItemProductInfoValid, adSliderFullCardInfo is not support OverSlideJump", null);
            SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
            return false;
        }
        w0 w0Var = x0Var.f375057e;
        if (w0Var == null || (listC = w0Var.c()) == null) {
            SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
            return false;
        }
        if (listC.size() == x0Var.f375053a) {
            SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
            return true;
        }
        m2.e("AdSlideItemProductInfo", "isAdSlideItemProductInfoValid, productInfoList size is " + listC.size() + ", pushAdNum is " + x0Var.f375053a, null);
        SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo$Companion");
        return false;
    }
}
