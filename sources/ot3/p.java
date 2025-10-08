package ot3;

import android.text.TextUtils;
import bv3.b0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.df5;
import wq4.me3;
import wq4.ne3;

/* loaded from: classes4.dex */
public class p extends a {
    public p(String str, String str2, String str3, String str4) {
        M(new me3(), new ne3(), "/cgi-bin/mmoc-bin/adplayinfo/send_ad_coupon", 4743, str, str2, str3, str4);
    }

    @Override // ot3.a
    public void K(df5 df5Var, Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
        me3 me3Var = (me3) df5Var;
        SnsMethodCalculate.markStartTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
        if (me3Var == null || b0.d(objArr)) {
            SnsMethodCalculate.markEndTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
        } else {
            for (int i16 = 0; i16 < objArr.length; i16++) {
                Object obj = objArr[i16];
                if (obj instanceof String) {
                    if (i16 == 0) {
                        me3Var.f404863d = (String) obj;
                    } else if (i16 == 1) {
                        me3Var.f404864e = (String) obj;
                    } else if (i16 == 2) {
                        me3Var.f404865f = (String) obj;
                    } else if (i16 == 3) {
                        me3Var.f404866g = (String) obj;
                    }
                }
            }
            SnsMethodCalculate.markStartTimeMs("requestPrintOut", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
            TextUtils.isEmpty(me3Var.f404863d);
            TextUtils.isEmpty(me3Var.f404864e);
            TextUtils.isEmpty(me3Var.f404865f);
            TextUtils.isEmpty(me3Var.f404866g);
            SnsMethodCalculate.markEndTimeMs("requestPrintOut", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
            SnsMethodCalculate.markEndTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
        }
        SnsMethodCalculate.markEndTimeMs("fillRequestParam", "com.tencent.mm.plugin.sns.ad.netscene.NetSceneAdCouponCard");
    }
}
