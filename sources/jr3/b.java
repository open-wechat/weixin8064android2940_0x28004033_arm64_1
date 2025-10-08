package jr3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mr3.h;
import mr3.i;
import mt3.o0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public String f283243a = "";

    /* renamed from: b */
    public String f283244b = "";

    /* renamed from: c */
    public String f283245c = "";

    /* renamed from: d */
    public final Integer f283246d = 2;

    /* renamed from: e */
    public h f283247e;

    /* renamed from: f */
    public o0 f283248f;

    /* renamed from: g */
    public i f283249g;

    public static final b a(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("getAppMarketFromClickActionInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        SnsMethodCalculate.markStartTimeMs("getAppMarketFromClickActionInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams$Companion");
        b bVar = null;
        if (adClickActionInfo == null) {
            m2.e("AdOpenAppParams", "getAppMarketFromClickActionInfo, clickActionInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getAppMarketFromClickActionInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams$Companion");
        } else if (adClickActionInfo.f152821b != 2) {
            m2.e("AdOpenAppParams", "getAppMarketFromClickActionInfo, clickActionType is not download, clickActionType is " + adClickActionInfo.f152821b, null);
            SnsMethodCalculate.markEndTimeMs("getAppMarketFromClickActionInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams$Companion");
        } else {
            bVar = new b();
            i iVar = adClickActionInfo.I;
            SnsMethodCalculate.markStartTimeMs("setOpenAppMarketHalfScreenInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
            bVar.f283249g = iVar;
            SnsMethodCalculate.markEndTimeMs("setOpenAppMarketHalfScreenInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
            SnsMethodCalculate.markEndTimeMs("getAppMarketFromClickActionInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams$Companion");
        }
        SnsMethodCalculate.markEndTimeMs("getAppMarketFromClickActionInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        return bVar;
    }

    public final h b() {
        SnsMethodCalculate.markStartTimeMs("getOpenAppHalfScreenInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        h hVar = this.f283247e;
        SnsMethodCalculate.markEndTimeMs("getOpenAppHalfScreenInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        return hVar;
    }

    public final i c() {
        SnsMethodCalculate.markStartTimeMs("getOpenAppMarketHalfScreenInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        i iVar = this.f283249g;
        SnsMethodCalculate.markEndTimeMs("getOpenAppMarketHalfScreenInfo", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        return iVar;
    }

    public final o0 d() {
        SnsMethodCalculate.markStartTimeMs("getOpenAppReportParams", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        o0 o0Var = this.f283248f;
        SnsMethodCalculate.markEndTimeMs("getOpenAppReportParams", "com.tencent.mm.plugin.sns.ad.halfscreen.params.AdOpenAppParams");
        return o0Var;
    }
}
