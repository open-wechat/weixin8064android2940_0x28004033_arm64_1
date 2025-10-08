package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f374990a;

    /* renamed from: b, reason: collision with root package name */
    public final String f374991b;

    public m0(String str, String str2, kotlin.jvm.internal.i iVar) {
        this.f374990a = str;
        this.f374991b = str2;
    }

    public static final m0 b(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo$Companion");
        m0 m0Var = null;
        if (map == null || str == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo$Companion");
        } else {
            String str2 = (String) map.get(str.concat(".finderUsername"));
            if (str2 == null) {
                str2 = "";
            }
            String str3 = (String) map.get(str.concat(".finderLiveId"));
            m0 m0Var2 = new m0(str2, str3 != null ? str3 : "", null);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo$Companion");
            m0Var = m0Var2;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
        return m0Var;
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
        boolean z16 = false;
        String str = this.f374990a;
        if (!(str == null || str.length() == 0)) {
            String str2 = this.f374991b;
            if (!(str2 == null || str2.length() == 0)) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadLivingInfo");
        return z16;
    }
}
