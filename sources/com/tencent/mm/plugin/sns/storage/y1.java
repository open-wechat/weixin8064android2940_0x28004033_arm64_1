package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import gl.ha;
import wq4.ey5;
import wq4.fy5;
import wq4.kw2;
import wq4.vk0;

/* loaded from: classes4.dex */
public class y1 extends ha {

    /* renamed from: p1 */
    public static final ht4.e0 f156444p1 = ha.initAutoDBInfo(y1.class);

    public fy5 D0() {
        SnsMethodCalculate.markStartTimeMs("getSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
        try {
            fy5 fy5Var = (fy5) new fy5().parseFrom(this.field_snsuser);
            SnsMethodCalculate.markEndTimeMs("getSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
            return fy5Var;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getSnsUser", "com.tencent.mm.plugin.sns.storage.SnsExt");
            return null;
        }
    }

    public ey5 E0() {
        SnsMethodCalculate.markStartTimeMs("getSnsUserDateInfo", "com.tencent.mm.plugin.sns.storage.SnsExt");
        ey5 ey5Var = new ey5();
        if (!x8.M0(this.field_snsYearMonthInfo)) {
            try {
                ey5Var.parseFrom(this.field_snsYearMonthInfo);
            } catch (Exception unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSnsUserDateInfo", "com.tencent.mm.plugin.sns.storage.SnsExt");
        return ey5Var;
    }

    public void F0() {
        SnsMethodCalculate.markStartTimeMs("unLikeFlag", "com.tencent.mm.plugin.sns.storage.SnsExt");
        this.field_local_flag &= -3;
        SnsMethodCalculate.markEndTimeMs("unLikeFlag", "com.tencent.mm.plugin.sns.storage.SnsExt");
    }

    @Override // gl.ha, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsExt");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.SnsExt");
        return f156444p1;
    }

    public vk0 y0() {
        SnsMethodCalculate.markStartTimeMs("getFault", "com.tencent.mm.plugin.sns.storage.SnsExt");
        new kw2();
        vk0 vk0Var = new vk0();
        if (!x8.M0(this.field_faultS)) {
            try {
                kw2 kw2Var = (kw2) new kw2().parseFrom(this.field_faultS);
                if (kw2Var.f403509d.size() > 0) {
                    vk0Var = (vk0) kw2Var.f403509d.getFirst();
                }
            } catch (Exception unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("getFault", "com.tencent.mm.plugin.sns.storage.SnsExt");
        return vk0Var;
    }
}
