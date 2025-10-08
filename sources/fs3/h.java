package fs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import nx3.n0;

/* loaded from: classes4.dex */
public abstract class h {
    public static final String a(n0 n0Var) {
        String strO;
        SnsMethodCalculate.markStartTimeMs("validUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.PageDataExKt");
        if (n0Var == null || (strO = n0Var.n()) == null) {
            strO = n0Var != null ? n0Var.o() : null;
            if (strO == null) {
                strO = "";
            }
        }
        SnsMethodCalculate.markEndTimeMs("validUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.PageDataExKt");
        return strO;
    }
}
