package hy3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.x0;

/* loaded from: classes4.dex */
public class c extends a {
    public c() {
        super(new SnsInfo());
        k(true);
    }

    @Override // hy3.b
    public String B(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsTimeLineVending");
        m2.m("MicroMsg.SnsTimeLineVending", "updateDownLimitSeq", new Object[0]);
        l4.Jc().i();
        String strS0 = x0.s0(l4.ic().p3(j16, str.equals("") ? l4.Jc().i() / 2 : l4.Jc().i(), false));
        SnsMethodCalculate.markStartTimeMs("getRespMinSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        String str2 = this.f265699t;
        SnsMethodCalculate.markEndTimeMs("getRespMinSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        if (!str2.equals("") && strS0.compareTo(str2) >= 0) {
            strS0 = str2;
        }
        long j17 = l4.hc().R0("@__weixintimtline").y0().f412592e;
        if (j17 == 0) {
            SnsMethodCalculate.markEndTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsTimeLineVending");
            return strS0;
        }
        String strS02 = x0.s0(j17);
        if (strS0.equals("")) {
            SnsMethodCalculate.markEndTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsTimeLineVending");
            return strS02;
        }
        if (strS02.compareTo(strS0) > 0) {
            strS0 = strS02;
        }
        SnsMethodCalculate.markEndTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsTimeLineVending");
        return strS0;
    }

    @Override // hy3.b
    public String C(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsTimeLineVending");
        l4.Jc().i();
        String strS0 = x0.s0(l4.ic().m3(j16, l4.Jc().i(), false));
        SnsMethodCalculate.markStartTimeMs("getUnreadBottomSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        String str = this.f265700u;
        SnsMethodCalculate.markEndTimeMs("getUnreadBottomSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.BaseSnsVending");
        if (!str.equals("") && strS0.compareTo(str) > 0) {
            strS0 = "";
        }
        SnsMethodCalculate.markEndTimeMs("updateUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsTimeLineVending");
        return strS0;
    }
}
