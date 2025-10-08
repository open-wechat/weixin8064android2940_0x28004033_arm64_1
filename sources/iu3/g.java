package iu3;

import android.util.ArrayMap;
import android.util.SparseArray;
import android.util.SparseLongArray;
import bv3.b0;
import bv3.f0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import iw1.c0;
import java.util.LinkedList;
import java.util.Map;
import mt3.x;
import org.json.JSONObject;
import ot3.r;
import pw3.l0;
import pw3.x0;
import rd5.t0;
import uq3.l;
import uq3.m;
import uq3.m0;
import uq3.q0;
import wq4.v2;

/* loaded from: classes4.dex */
public class g {

    /* renamed from: b */
    public static volatile g f272555b;

    /* renamed from: c */
    public static final SparseLongArray f272556c;

    /* renamed from: a */
    public final Map f272557a = new ArrayMap();

    static {
        SparseLongArray sparseLongArray = new SparseLongArray();
        f272556c = sparseLongArray;
        sparseLongArray.append(1, 1800000L);
        sparseLongArray.append(2, 300000L);
        sparseLongArray.append(TPGeneralError.FAILED, 5000L);
        sparseLongArray.append(1000003, 60000L);
        sparseLongArray.append(3, 3600000L);
        sparseLongArray.append(10, 60000L);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(iu3.g r16, com.tencent.mm.plugin.sns.storage.SnsInfo r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iu3.g.a(iu3.g, com.tencent.mm.plugin.sns.storage.SnsInfo, int, boolean):void");
    }

    public static g e() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        if (f272555b == null) {
            synchronized (g.class) {
                try {
                    if (f272555b == null) {
                        f272555b = new g();
                    }
                } catch (Throwable th6) {
                    SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                    throw th6;
                }
            }
        }
        g gVar = f272555b;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        return gVar;
    }

    public void b(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("doForceLivingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        try {
            g(i16, snsInfo, false);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doForceLivingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
    }

    public void c(int i16, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("doLivingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        try {
            g(i16, snsInfo, true);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("doLivingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
    }

    public final v2[] d(String str, v2[] v2VarArr, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("filterRequestParams", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        if (v2VarArr == null) {
            SnsMethodCalculate.markEndTimeMs("filterRequestParams", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (v2 v2Var : v2VarArr) {
            if (v2Var != null) {
                int i16 = v2Var.f412163d;
                SnsMethodCalculate.markStartTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                boolean zF = f(str, i16, null, z16);
                SnsMethodCalculate.markEndTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                if (zF) {
                    linkedList.add(v2Var);
                }
            }
        }
        v2[] v2VarArr2 = (v2[]) linkedList.toArray(new v2[0]);
        SnsMethodCalculate.markEndTimeMs("filterRequestParams", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        return v2VarArr2;
    }

    public final boolean f(String str, int i16, m mVar, boolean z16) {
        i iVar;
        long j16;
        long j17;
        SparseArray sparseArray;
        SnsMethodCalculate.markStartTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        Map map = this.f272557a;
        SparseArray sparseArray2 = (SparseArray) ((ArrayMap) map).get(str);
        if (sparseArray2 == null) {
            sparseArray2 = new SparseArray();
            ((ArrayMap) map).put(str, sparseArray2);
        }
        SparseArray sparseArray3 = sparseArray2;
        l lVar = null;
        boolean z17 = true;
        if (z16) {
            iVar = (i) sparseArray3.get(i16);
            if (iVar != null) {
                if (f0.b() - iVar.f272558a < iVar.f272559b) {
                    z17 = false;
                }
            }
        } else {
            iVar = null;
        }
        boolean z18 = z17;
        if (z18) {
            SnsMethodCalculate.markStartTimeMs("keepRequestTime", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            if (mVar != null && (sparseArray = mVar.f374989a) != null) {
                lVar = (l) sparseArray.get(i16);
            }
            long jB = f0.b();
            if (iVar == null) {
                long j18 = f272556c.get(i16, 5000L);
                if (lVar != null) {
                    j16 = j18;
                    long j19 = lVar.f374976b;
                    if (j19 > 5000) {
                        j17 = j19;
                    }
                    iVar = new i(jB, j17, i16);
                } else {
                    j16 = j18;
                }
                j17 = j16;
                iVar = new i(jB, j17, i16);
            } else {
                SnsMethodCalculate.markStartTimeMs("setLastRequestTime", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.RequestTime");
                iVar.f272558a = jB;
                SnsMethodCalculate.markEndTimeMs("setLastRequestTime", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.RequestTime");
            }
            SnsMethodCalculate.markEndTimeMs("keepRequestTime", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            sparseArray3.put(i16, iVar);
        }
        SnsMethodCalculate.markEndTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        return z18;
    }

    public final void g(int i16, SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("livingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        if (snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("livingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            return;
        }
        if (snsInfo.getAdXml().adLiveInfo != null) {
            int i17 = snsInfo.getAdXml().adLiveInfo.f375003a;
            v2[] v2VarArr = null;
            if (i17 == 0) {
                SnsMethodCalculate.markStartTimeMs("doWeAppLivingRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                String strV = x0.V(snsInfo);
                ADInfo adInfo = snsInfo.getAdInfo();
                if (i16 == 2) {
                    adInfo = snsInfo.getAtAdInfo();
                }
                String str = adInfo != null ? adInfo.uxInfo : "";
                SnsMethodCalculate.markStartTimeMs("makeWeAppLivingRequestParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdDynamicUpdateItemHelper");
                if (snsInfo.getAdXml() == null || snsInfo.getAdXml().adLiveInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("makeWeAppLivingRequestParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdDynamicUpdateItemHelper");
                } else {
                    q0 q0Var = snsInfo.getAdXml().adLiveInfo;
                    if (q0Var.f375003a == 0) {
                        v2VarArr = new v2[1];
                        try {
                            v2 v2Var = new v2();
                            v2Var.f412163d = 2;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("liveParams", q0Var.f375004b);
                            v2Var.f412164e = jSONObject.toString();
                            v2VarArr[0] = v2Var;
                        } catch (Throwable unused) {
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("makeWeAppLivingRequestParams", "com.tencent.mm.plugin.sns.ad.widget.living.AdDynamicUpdateItemHelper");
                }
                v2[] v2VarArrD = d(strV, v2VarArr, z16);
                if (b0.g(v2VarArrD)) {
                    new r(strV, str, v2VarArrD).N(new a(this));
                }
                SnsMethodCalculate.markEndTimeMs("doWeAppLivingRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            } else if (i17 == 1) {
                SnsMethodCalculate.markStartTimeMs("requestFinderLivingNoticeState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                AdClickActionInfo adClickActionInfo = snsInfo.getAdXml().adCardActionBtnInfo != null ? snsInfo.getAdXml().adCardActionBtnInfo.clickActionInfo : null;
                if (adClickActionInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("requestFinderLivingNoticeState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                } else {
                    String strV2 = x0.V(snsInfo);
                    SnsMethodCalculate.markStartTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                    boolean zF = f(strV2, TPGeneralError.FAILED, null, z16);
                    SnsMethodCalculate.markEndTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                    if (zF) {
                        fr3.h.c(strV2, adClickActionInfo.finderUsername, adClickActionInfo.X, new d(this));
                        SnsMethodCalculate.markEndTimeMs("requestFinderLivingNoticeState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                    } else {
                        m2.j("SnsAd.DynamicUpdate", "requestFinderLivingNoticeState: is the time not expired??", null);
                        SnsMethodCalculate.markEndTimeMs("requestFinderLivingNoticeState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                    }
                }
            } else if (i17 == 2) {
                SnsMethodCalculate.markStartTimeMs("requestFinderLivingState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
                q0 q0Var2 = snsInfo.getAdXml().adLiveInfo;
                h(x0.V(snsInfo), q0Var2.f375005c, q0Var2.f375006d, z16);
                SnsMethodCalculate.markEndTimeMs("requestFinderLivingState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            }
        } else if (snsInfo.getAdXml().adHeadLivingInfo != null) {
            SnsMethodCalculate.markStartTimeMs("requestFinderLivingStateByAdHeadLivingInfo", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            m0 m0Var = snsInfo.getAdXml().adHeadLivingInfo;
            String strV3 = x0.V(snsInfo);
            m0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
            SnsMethodCalculate.markEndTimeMs("getFinderUsername", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
            SnsMethodCalculate.markStartTimeMs("getFinderLiveId", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
            SnsMethodCalculate.markEndTimeMs("getFinderLiveId", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
            h(strV3, m0Var.f374990a, m0Var.f374991b, z16);
            SnsMethodCalculate.markEndTimeMs("requestFinderLivingStateByAdHeadLivingInfo", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        }
        SnsMethodCalculate.markEndTimeMs("livingStatusRequest", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
    }

    public final void h(String str, String str2, String str3, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("requestFinderLivingState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        SnsMethodCalculate.markStartTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        boolean zF = f(str, 1000003, null, z16);
        SnsMethodCalculate.markEndTimeMs("isIntervalTimeExpired", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        if (zF) {
            fr3.h.d(str, str2, str3, new e(this));
            SnsMethodCalculate.markEndTimeMs("requestFinderLivingState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        } else {
            m2.j("SnsAd.DynamicUpdate", "requestFinderLivingState: is the time not expired??", null);
            SnsMethodCalculate.markEndTimeMs("requestFinderLivingState", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        }
    }

    public void i(SnsInfo snsInfo, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateFinderLivingProduct", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        if (!x.h(snsInfo)) {
            SnsMethodCalculate.markEndTimeMs("updateFinderLivingProduct", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
            return;
        }
        boolean z17 = l0.l0(c0.clicfg_ad_enable_update_living_product, 1) > 0;
        String strV = x0.V(snsInfo);
        m2.j("SnsAd.DynamicUpdate", "--updateAdFinderLivingProduct, snsId=" + strV + ", src=" + i16 + ", careTime=" + z16 + ", isEnableUpdate=" + z17, null);
        if (!z17) {
            SnsMethodCalculate.markEndTimeMs("updateFinderLivingProduct", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        } else {
            ((t0) t0.f344539d).g(new b(this, snsInfo, i16, z16, strV));
            SnsMethodCalculate.markEndTimeMs("updateFinderLivingProduct", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager");
        }
    }
}
