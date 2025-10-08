package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class g1 {
    public static SnsInfo a(String str) {
        SnsMethodCalculate.markStartTimeMs("get", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        if (r2.g(str)) {
            SnsInfo snsInfoE1 = l4.ic().e1(r2.n(str));
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
            return snsInfoE1;
        }
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(r2.n(str));
        if (adSnsInfoX0 == null) {
            SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
            return null;
        }
        SnsInfo snsInfoConvertToSnsInfo = adSnsInfoX0.convertToSnsInfo();
        SnsMethodCalculate.markEndTimeMs("get", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        return snsInfoConvertToSnsInfo;
    }

    public static SnsInfo b(String str) {
        SnsMethodCalculate.markStartTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        if (r2.g(str)) {
            SnsInfo snsInfoG1 = l4.ic().G1(r2.m(str));
            SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
            return snsInfoG1;
        }
        AdSnsInfo adSnsInfoS0 = l4.Ba().S0(r2.m(str));
        if (adSnsInfoS0 == null) {
            SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
            return null;
        }
        SnsInfo snsInfoConvertToSnsInfo = adSnsInfoS0.convertToSnsInfo();
        SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        return snsInfoConvertToSnsInfo;
    }

    public static boolean c(SnsInfo snsInfo) {
        boolean zS4;
        androidx.lifecycle.c1 c1VarA;
        androidx.lifecycle.c1 c1VarA2;
        SnsMethodCalculate.markStartTimeMs("replace", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        if (snsInfo.isAd()) {
            AdSnsInfo adSnsInfo = snsInfo.getAdSnsInfo();
            zS4 = l4.Ba().replace(adSnsInfo);
            if (zS4) {
                synchronized (ug0.k.f372755i) {
                    rg0.j1.b().c();
                    if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                        throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                    }
                    c1VarA2 = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                }
                ((pz3.f) ((pz3.g) c1VarA2).C3(pz3.f.class)).R3(adSnsInfo.localid, kt4.b.f294021d);
            }
        } else {
            zS4 = l4.ic().s4(snsInfo);
            if (zS4) {
                synchronized (ug0.k.f372755i) {
                    rg0.j1.b().c();
                    if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                        throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                    }
                    c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                }
                ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).W3(snsInfo.field_snsId, kt4.b.f294021d);
            }
        }
        SnsMethodCalculate.markEndTimeMs("replace", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        return zS4;
    }

    public static boolean d(String str, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("update", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        if (r2.g(str)) {
            boolean zG4 = l4.ic().G4(r2.n(str), snsInfo);
            SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
            return zG4;
        }
        boolean zG1 = l4.Ba().g1(r2.n(str), snsInfo.getAdSnsInfo());
        SnsMethodCalculate.markEndTimeMs("update", "com.tencent.mm.plugin.sns.storage.MergeInfoStorage");
        return zG1;
    }
}
