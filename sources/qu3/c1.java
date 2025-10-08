package qu3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.pe3;

/* loaded from: classes4.dex */
public class c1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f340261d;

    /* renamed from: e, reason: collision with root package name */
    public final String f340262e;

    /* renamed from: f, reason: collision with root package name */
    public ADInfo f340263f;

    public c1(int i16, String str, z0 z0Var) {
        this.f340261d = i16;
        this.f340262e = str;
    }

    public static /* synthetic */ ADInfo a(c1 c1Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        ADInfo aDInfo = c1Var.f340263f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        return aDInfo;
    }

    public static void b(c1 c1Var, String str) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        c1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        long jE0 = pw3.x0.E0(str);
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(jE0);
        if (adSnsInfoX0 == null) {
            m2.e("DynamicDataReqHelper", "adInfo can not get from DB due to adsnsinfo is null, longSnsId = " + jE0 + ", snsId = " + str, null);
            SnsMethodCalculate.markEndTimeMs("setAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        } else {
            c1Var.f340263f = adSnsInfoX0.getAdInfo();
            SnsMethodCalculate.markEndTimeMs("setAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        }
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
    }

    public static void c(c1 c1Var, pw3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        c1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        aVar.f331354b = null;
        aVar.f331357e = null;
        aVar.f331358f = null;
        aVar.f331356d.clear();
        SnsMethodCalculate.markEndTimeMs("clear", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
    }

    public static void d(c1 c1Var, pw3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        c1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("updateInMainThread", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        if (c1Var.f340263f == null || aVar == null) {
            m2.e("DynamicDataReqHelper", "adInfo or adChainData is null", null);
            SnsMethodCalculate.markEndTimeMs("updateInMainThread", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        } else {
            x3.h(new a1(c1Var, aVar));
            SnsMethodCalculate.markEndTimeMs("updateInMainThread", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        }
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
        if (n1Var instanceof mt3.n0) {
            try {
                pe3 pe3Var = (pe3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                StringBuilder sb6 = new StringBuilder("errType = ");
                sb6.append(i16);
                sb6.append(", errCode = ");
                sb6.append(i17);
                sb6.append(", snsId = ");
                sb6.append(this.f340262e);
                sb6.append(", rsp.sns_ad_id = ");
                sb6.append(pe3Var == null ? "" : pe3Var.f407309e);
                m2.j("DynamicDataReqHelper", sb6.toString(), null);
                if (i16 == 0 && i17 == 0 && pe3Var != null) {
                    int i18 = pe3Var.f407308d;
                    String str2 = pe3Var.f407309e;
                    String str3 = pe3Var.f407310f;
                    int i19 = this.f340261d;
                    if (i19 == 1 && i19 == i18 && !x8.N0(this.f340262e, str3) && this.f340262e.equals(str2)) {
                        String str4 = this.f340262e;
                        SnsMethodCalculate.markStartTimeMs("updateAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
                        ((rd5.t0) rd5.t0.f344539d).g(new b1(this, str4, str3));
                        SnsMethodCalculate.markEndTimeMs("updateAdInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
                    }
                }
                rg0.j1.d().s(n1Var.getType(), this);
            } catch (Throwable th6) {
                m2.e("DynamicDataReqHelper", "NetSceneDynamicAdDataUpdate onSceneEnd exp=" + th6.toString() + ", snsId = " + this.f340262e, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ad.timeline.helper.DynamicDataReqHelper$AdChainSceneEndCallback");
    }
}
