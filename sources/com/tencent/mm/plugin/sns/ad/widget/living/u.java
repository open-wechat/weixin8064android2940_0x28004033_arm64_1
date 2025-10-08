package com.tencent.mm.plugin.sns.ad.widget.living;

import bv4.n0;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import pw3.x0;

/* loaded from: classes4.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(SnsInfo snsInfo) {
        String str;
        String str2;
        uq3.d0 d0VarA;
        Long lA;
        uq3.d0 d0VarA2;
        uq3.d0 d0VarA3;
        uq3.d0 d0VarA4;
        SnsMethodCalculate.markStartTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
            return false;
        }
        if (snsInfo.getAdXml().adFinderLiveStreamInfo == null) {
            SnsMethodCalculate.markEndTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
            return false;
        }
        uq3.f0 f0Var = snsInfo.getAdXml().adFinderLiveStreamInfo;
        if (f0Var == null || f0Var.a() == null) {
            SnsMethodCalculate.markEndTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
            return false;
        }
        String[] strArr = new String[3];
        uq3.f0 f0Var2 = snsInfo.getAdXml().adFinderLiveStreamInfo;
        String str3 = null;
        if (f0Var2 == null || (d0VarA4 = f0Var2.a()) == null) {
            str = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getFinderLiveExportId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
            str = d0VarA4.f374878a;
            SnsMethodCalculate.markEndTimeMs("getFinderLiveExportId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
        }
        strArr[0] = str;
        uq3.f0 f0Var3 = snsInfo.getAdXml().adFinderLiveStreamInfo;
        if (f0Var3 == null || (d0VarA3 = f0Var3.a()) == null) {
            str2 = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getFinderLiveFeedNonceId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
            str2 = d0VarA3.f374880c;
            SnsMethodCalculate.markEndTimeMs("getFinderLiveFeedNonceId", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
        }
        strArr[1] = str2;
        uq3.f0 f0Var4 = snsInfo.getAdXml().adFinderLiveStreamInfo;
        if (f0Var4 != null && (d0VarA2 = f0Var4.a()) != null) {
            SnsMethodCalculate.markStartTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
            String str4 = d0VarA2.f374881d;
            SnsMethodCalculate.markEndTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveStreamInfo$FinderLiveInfo");
            str3 = str4;
        }
        strArr[2] = str3;
        if (!x8.N0(strArr)) {
            uq3.f0 f0Var5 = snsInfo.getAdXml().adFinderLiveStreamInfo;
            if (!((f0Var5 == null || (d0VarA = f0Var5.a()) == null || (lA = d0VarA.a()) == null || 0 != lA.longValue()) ? false : true)) {
                SnsMethodCalculate.markEndTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowAdLivingStream", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
        return false;
    }

    public final u2 b() {
        SnsMethodCalculate.markStartTimeMs("getBitmapCache", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getBitmapCache$cp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        u2 u2Var = v.f153981f;
        SnsMethodCalculate.markEndTimeMs("access$getBitmapCache$cp", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper");
        SnsMethodCalculate.markEndTimeMs("getBitmapCache", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
        return u2Var;
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("isAdLivingFrequencyLimit", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
        try {
            boolean z16 = true;
            int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_living_frequency_limit, 1);
            m2.j("MicroMsg.AdLivingStreamHelper", "isAdLivingFrequencyLimit is " + iSa, null);
            if (iSa != 1) {
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("isAdLivingFrequencyLimit", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
            return z16;
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdLivingStreamHelper", "isAdLivingFrequencyLimit, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isAdLivingFrequencyLimit", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
            return false;
        }
    }

    public final void d(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("sendPauseAdLivingEvent", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
        if (a(snsInfo)) {
            SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
            snsAdLivingStreamJumpEvent.f52135g.f212446a = x0.V(snsInfo);
            snsAdLivingStreamJumpEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("sendPauseAdLivingEvent", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamHelper$Companion");
    }
}
