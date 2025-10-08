package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import wq4.pu5;
import wq4.x4;

/* loaded from: classes4.dex */
public final class s0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f156386e;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f156387d;

    static {
        ht4.e0 e0Var = r0.B;
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo");
        SnsMethodCalculate.markEndTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo");
        ht4.e0 e0Var2 = r0.B;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo$Companion");
        String createSQLs = ht4.l0.getCreateSQLs(e0Var2, "AdPullRecordsInfo");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        f156386e = new String[]{createSQLs};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s0(ht4.i0 i0Var) {
        ht4.e0 e0Var = r0.B;
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo");
        SnsMethodCalculate.markEndTimeMs("access$getInfo$cp", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo");
        ht4.e0 e0Var2 = r0.B;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo$Companion");
        super(i0Var, e0Var2, "AdPullRecordsInfo", null);
        this.f156387d = i0Var;
    }

    public static final void G0(List list) {
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("insertTimelineAdObj", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
        SnsMethodCalculate.markStartTimeMs("insertTimelineAdObj", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage$Companion");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                x4 x4Var = (x4) it.next();
                if (x4Var != null) {
                    r0 r0Var = new r0();
                    pu5 pu5Var = x4Var.f413981d;
                    r0Var.field_snsid = pw3.x0.t0((pu5Var == null || (snsObject = pu5Var.f407656d) == null) ? 0L : snsObject.Id);
                    ADInfo aDInfo = new ADInfo(yy0.j1.g(x4Var.f413982e));
                    r0Var.field_aid = aDInfo.aid;
                    r0Var.field_storeTime = kc.e();
                    r0Var.field_isAsync = 0;
                    r0Var.field_isSelected = 1;
                    r0Var.field_sessionKey = aDInfo.sessionKeyAd;
                    r0Var.field_traceid = aDInfo.traceid;
                    com.tencent.mm.sdk.platformtools.m2.j("AdPullRecordsInfoStorage", "insert called with: ad = " + r0Var.field_snsid, null);
                    l4.ya().insert(r0Var);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("insertTimelineAdObj", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage$Companion");
        SnsMethodCalculate.markEndTimeMs("insertTimelineAdObj", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfoStorage");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final org.json.JSONObject x0() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.s0.x0():org.json.JSONObject");
    }
}
