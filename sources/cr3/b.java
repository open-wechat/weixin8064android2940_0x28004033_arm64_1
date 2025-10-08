package cr3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(SnsInfo snsInfo, Context context) {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("checkHideDownload", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        if (!e(snsInfo)) {
            SnsMethodCalculate.markEndTimeMs("checkHideDownload", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return true;
        }
        if (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) {
            SnsMethodCalculate.markEndTimeMs("checkHideDownload", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return true;
        }
        a aVar = adXml.adCheckDownloadAppInfo;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("isSupportAndroid", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        Integer num = aVar.f205543e;
        boolean z16 = (num != null && num.intValue() == 0) || (num != null && num.intValue() == 2);
        SnsMethodCalculate.markEndTimeMs("isSupportAndroid", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
        if (!z16) {
            a aVar2 = adXml.adCheckDownloadAppInfo;
            aVar2.getClass();
            SnsMethodCalculate.markStartTimeMs("getWarningAndroid", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
            SnsMethodCalculate.markEndTimeMs("getWarningAndroid", "com.tencent.mm.plugin.sns.ad.download.AdCheckDownloadAppInfo");
            if (!x8.K0(aVar2.f205544f)) {
                m2.s("AdDownloadHelper", "checkHideDownload, is not support Android", null);
                SnsMethodCalculate.markEndTimeMs("checkHideDownload", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
                return true;
            }
        }
        if (!mx3.k.g().m(context, adXml.adCheckDownloadAppInfo.l())) {
            SnsMethodCalculate.markEndTimeMs("checkHideDownload", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        m2.s("AdDownloadHelper", "checkHideDownload, isPkgInstalled", null);
        SnsMethodCalculate.markEndTimeMs("checkHideDownload", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        return true;
    }

    public final boolean b(jr3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("checkJumpDownloadHalfScreenParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkJumpDownloadHalfScreenParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        if (aVar.d() == null) {
            SnsMethodCalculate.markEndTimeMs("checkJumpDownloadHalfScreenParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        StringBuilder sb6 = new StringBuilder("checkJumpDownloadHalfScreenParamsValid, appId is ");
        sb6.append(aVar.b());
        sb6.append(", packageName is ");
        sb6.append(aVar.f());
        sb6.append(", downloadUrl is ");
        mr3.g gVarD = aVar.d();
        sb6.append(gVarD != null ? gVarD.b() : null);
        sb6.append(", md5 is ");
        mr3.g gVarD2 = aVar.d();
        sb6.append(gVarD2 != null ? gVarD2.c() : null);
        m2.j("AdDownloadHelper", sb6.toString(), null);
        String[] strArr = new String[4];
        strArr[0] = aVar.b();
        strArr[1] = aVar.f();
        mr3.g gVarD3 = aVar.d();
        strArr[2] = gVarD3 != null ? gVarD3.b() : null;
        mr3.g gVarD4 = aVar.d();
        strArr[3] = gVarD4 != null ? gVarD4.c() : null;
        if (x8.N0(strArr)) {
            SnsMethodCalculate.markEndTimeMs("checkJumpDownloadHalfScreenParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("checkJumpDownloadHalfScreenParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        return true;
    }

    public final boolean c(a aVar) {
        SnsMethodCalculate.markStartTimeMs("checkShowComplianceParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("checkShowComplianceParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        String strN = aVar.n();
        if (!(strN == null || strN.length() == 0)) {
            SnsMethodCalculate.markEndTimeMs("checkShowComplianceParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        String strE = aVar.e();
        if (strE == null || strE.length() == 0) {
            String strH = aVar.h();
            if (strH == null || strH.length() == 0) {
                String strM = aVar.m();
                if (strM == null || strM.length() == 0) {
                    String strB = aVar.b();
                    if (strB == null || strB.length() == 0) {
                        String strG = aVar.g();
                        if (strG == null || strG.length() == 0) {
                            String strA = aVar.a();
                            if (strA == null || strA.length() == 0) {
                                String strO = aVar.o();
                                if (strO == null || strO.length() == 0) {
                                    String strF = aVar.f();
                                    if (strF == null || strF.length() == 0) {
                                        SnsMethodCalculate.markEndTimeMs("checkShowComplianceParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkShowComplianceParamsValid", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        return true;
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("clearDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        SnsMethodCalculate.markStartTimeMs("getDownloadInfoRequestTimeMap", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getDownloadInfoRequestTimeMap$cp", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        HashMap map = k.f205600i;
        SnsMethodCalculate.markEndTimeMs("access$getDownloadInfoRequestTimeMap$cp", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper");
        SnsMethodCalculate.markEndTimeMs("getDownloadInfoRequestTimeMap", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        map.clear();
        SnsMethodCalculate.markEndTimeMs("clearDownloadInfo", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
    }

    public final boolean e(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        if (snsInfo == null || !snsInfo.isAd()) {
            m2.s("AdDownloadHelper", "isAdDownloadType, snsInfo is not ad", null);
            SnsMethodCalculate.markEndTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        if (snsInfo.getAdXml().adCheckDownloadAppInfo == null) {
            m2.s("AdDownloadHelper", "isAdDownloadType, adCheckDownloadAppInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return false;
        }
        if (!x8.N0(snsInfo.getAdXml().adCheckDownloadAppInfo.k(), snsInfo.getAdXml().adCheckDownloadAppInfo.l())) {
            SnsMethodCalculate.markEndTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
            return true;
        }
        m2.s("AdDownloadHelper", "isAdDownloadType, openSdkAppIdAndroid or packageName or appPageUrlAndroid or channelId is null", null);
        SnsMethodCalculate.markEndTimeMs("isAdDownloadType", "com.tencent.mm.plugin.sns.ad.download.AdDownloadHelper$Companion");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0193 A[Catch: JSONException -> 0x018e, TRY_LEAVE, TryCatch #0 {JSONException -> 0x018e, blocks: (B:47:0x0185, B:55:0x0193), top: B:60:0x0185 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(cr3.a r14, wq4.xv r15) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cr3.b.f(cr3.a, wq4.xv):void");
    }
}
