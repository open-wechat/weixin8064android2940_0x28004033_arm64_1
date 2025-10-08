package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.i9;
import java.util.List;
import wq4.kc5;
import wq4.pu5;

/* loaded from: classes4.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f154935a = new u();

    public final void a(List list, int i16) {
        Object[] objArr;
        List list2 = list;
        SnsMethodCalculate.markStartTimeMs("insertAd", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
        Object[] objArr2 = null;
        if (i9.MomentAds.h()) {
            com.tencent.mm.sdk.platformtools.m2.s("AdPullStorageLogic", "insert, forbid ad", null);
            pw3.m0.b(1697, 78);
            SnsMethodCalculate.markEndTimeMs("insertAd", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
            return;
        }
        if (list2 == null || i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("AdPullStorageLogic", "adlist is " + list + ", createTime is " + i16, null);
            SnsMethodCalculate.markEndTimeMs("insertAd", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
            return;
        }
        StringBuilder sb6 = new StringBuilder("adList[");
        int size = list.size();
        int i17 = 0;
        boolean z16 = false;
        while (i17 < size) {
            wq4.x4 x4Var = (wq4.x4) list2.get(i17);
            if (x4Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "ad is null", objArr2);
            } else {
                pu5 pu5Var = x4Var.f413981d;
                if (pu5Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "item.SnsADObject is null", objArr2);
                } else if (pu5Var.f407656d == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "item.SnsADObject.SnsObject is null", objArr2);
                } else {
                    String strG = yy0.j1.g(x4Var.f413982e);
                    String strG2 = yy0.j1.g(x4Var.f413981d.f407657e);
                    String strF = yy0.j1.f(x4Var.f413981d.f407656d.ObjectDesc);
                    ADInfo aDInfo = new ADInfo(strG);
                    com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "insert ad, skXml %s, adXml %s, snsXml %s", strG, strG2, strF);
                    nr3.f3.f(aDInfo.adIPv4Url);
                    String strT0 = pw3.x0.t0(x4Var.f413981d.f407656d.Id);
                    try {
                        sb6.append(strT0);
                        sb6.append(",");
                        sb6.append(aDInfo.ad_sns_pos);
                        sb6.append("|");
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("AdPullStorageLogic", "log exp=" + e16, null);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "insert ad, create adinfo time  " + i16 + " pos " + aDInfo.ad_sns_pos, null);
                    int iCurrentTimeMillis = (int) (System.currentTimeMillis() / ((long) 1000));
                    StringBuilder sb7 = new StringBuilder("insert ad, gettime ");
                    sb7.append(iCurrentTimeMillis);
                    com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", sb7.toString(), null);
                    x.o(x4Var, i16, iCurrentTimeMillis);
                    AdSnsInfo adSnsInfoX0 = l4.Ba().x0(x4Var.f413981d.f407656d.Id);
                    if (adSnsInfoX0 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "insert ad, snsId=" + strT0 + ", exposureTime=" + adSnsInfoX0.field_exposureTime + ", , expouseCnt=" + adSnsInfoX0.field_exposureCount + ", isExposued=" + adSnsInfoX0.isExposured() + ", adDupSnsIdDel=" + aDInfo.adDupSnsIdDel, null);
                        if (aDInfo.adDupSnsIdDel == 1) {
                            nr3.b0.c(adSnsInfoX0);
                        }
                        wq4.i3 remindInfoGroup = adSnsInfoX0.getRemindInfoGroup();
                        if (remindInfoGroup == null) {
                            remindInfoGroup = new wq4.i3();
                        }
                        kc5 kc5Var = x4Var.f413984g;
                        remindInfoGroup.f401303d = kc5Var;
                        if (kc5Var != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "insert ad, update timeline remind info , aid64:%d, aid:%d", Long.valueOf(kc5Var.f403040i), Integer.valueOf(remindInfoGroup.f401303d.f403035d));
                        }
                        adSnsInfoX0.setRemindInfoGroup(remindInfoGroup);
                        adSnsInfoX0.setLocalVisible();
                        l4.Ba().replace(adSnsInfoX0);
                        SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
                        if (qu3.l0.a(snsInfoConvertToSnsInfo)) {
                            l4.dd().k(snsInfoConvertToSnsInfo);
                            z16 = true;
                        }
                    }
                    x.u(x4Var.f413981d.f407656d.Id, aDInfo);
                    try {
                        String strT02 = pw3.x0.t0(x4Var.f413981d.f407656d.Id);
                        if (!qu3.d1.b(aDInfo, strT02)) {
                            qu3.d1.c(1, strT02, aDInfo, x4Var.f413981d.f407656d, adSnsInfoX0.convertToSnsInfo());
                        }
                        objArr = null;
                    } catch (Throwable th6) {
                        objArr = null;
                        com.tencent.mm.sdk.platformtools.m2.e("AdPullStorageLogic", th6.toString(), null);
                    }
                    i17++;
                    objArr2 = objArr;
                    list2 = list;
                }
            }
            objArr = objArr2;
            i17++;
            objArr2 = objArr;
            list2 = list;
        }
        Object[] objArr3 = objArr2;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "the on line video preload start in AdSnsInfoStorageLogic ", objArr3);
            l4.dd().u();
        }
        try {
            sb6.append("],  ");
            com.tencent.mm.sdk.platformtools.m2.j("AdPullStorageLogic", "insert ad, " + ((Object) sb6), null);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("AdPullStorageLogic", "log exp=" + e17, null);
        }
        SnsMethodCalculate.markEndTimeMs("insertAd", "com.tencent.mm.plugin.sns.model.AdOpStorageLogic");
    }
}
