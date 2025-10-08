package hy3;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pw3.x0;
import rg0.j1;

/* loaded from: classes4.dex */
public class d extends a {
    public final String E;
    public final boolean F;

    public d(String str, boolean z16) {
        super(new SnsInfo());
        this.E = str;
        this.F = z16;
        k(true);
    }

    @Override // hy3.b
    public String B(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
        l4.Jc().i();
        String strS0 = x0.s0(l4.ic().P3(j16, l4.Jc().j(this.E), this.E, this.F));
        if (!this.f265699t.equals("") && strS0.compareTo(this.f265699t) >= 0) {
            strS0 = this.f265699t;
        }
        long j17 = l4.hc().R0(this.E).y0().f412592e;
        if (j17 == 0) {
            SnsMethodCalculate.markEndTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
            return strS0;
        }
        String strS02 = x0.s0(j17);
        if (strS0.equals("")) {
            SnsMethodCalculate.markEndTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
            return strS02;
        }
        if (strS02.compareTo(strS0) > 0) {
            strS0 = strS02;
        }
        SnsMethodCalculate.markEndTimeMs("updateDownLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
        return strS0;
    }

    @Override // hy3.b
    public String C(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
        SnsMethodCalculate.markEndTimeMs("updateUpLimitSeq", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
        return null;
    }

    @Override // hy3.a, x55.c
    public Cursor j() {
        SnsMethodCalculate.markStartTimeMs("prepareCursorAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
        D();
        j1.i();
        String str = (String) j1.u().d().l(2, null);
        String str2 = this.E;
        boolean zEquals = str2.equals(str);
        a2 a2VarIc = l4.ic();
        String strQ = q();
        a2VarIc.getClass();
        SnsMethodCalculate.markStartTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        Cursor cursorV2 = a2VarIc.v2(false, str2, 0, zEquals, strQ, 0, 0);
        SnsMethodCalculate.markEndTimeMs("getCursorByUserNameNotBuff", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("prepareCursorAsynchronous", "com.tencent.mm.plugin.sns.ui.adapter.vending.SnsUserPageVending");
        return cursorV2;
    }
}
