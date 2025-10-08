package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w3 {

    /* renamed from: a, reason: collision with root package name */
    public final String f313904a;

    /* renamed from: b, reason: collision with root package name */
    public final String f313905b;

    /* renamed from: c, reason: collision with root package name */
    public final int f313906c;

    public w3(String str, String str2, int i16) {
        this.f313904a = str;
        this.f313905b = str2;
        this.f313906c = i16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader$WeAppInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader$WeAppInfo");
            return true;
        }
        if (obj instanceof w3) {
            w3 w3Var = (w3) obj;
            if (this.f313906c == w3Var.f313906c && ym5.l.c(this.f313904a, w3Var.f313904a) && ym5.l.c(this.f313905b, w3Var.f313905b)) {
                SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader$WeAppInfo");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader$WeAppInfo");
        return false;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader$WeAppInfo");
        String str = this.f313904a + "|" + this.f313906c + "|" + this.f313905b;
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.AdWeAppPreloader$WeAppInfo");
        return str;
    }
}
