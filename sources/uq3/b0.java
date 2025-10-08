package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    public String f374850a;

    /* renamed from: b, reason: collision with root package name */
    public String f374851b;

    /* renamed from: c, reason: collision with root package name */
    public String f374852c;

    /* renamed from: d, reason: collision with root package name */
    public String f374853d;

    public static b0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo");
            return null;
        }
        String str2 = (String) map.get(str + ".finderUsername");
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo");
            return null;
        }
        try {
            b0 b0Var = new b0();
            boolean z16 = x8.f182599a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            b0Var.f374850a = str2;
            String str4 = (String) map.get(str + ".finderLiveId");
            if (str4 == null) {
                str4 = "";
            }
            b0Var.f374851b = str4;
            String str5 = (String) map.get(str + ".finderLiveFeedExportId");
            if (str5 == null) {
                str5 = "";
            }
            b0Var.f374852c = str5;
            String str6 = (String) map.get(str + ".finderLiveFeedNonceId");
            if (str6 != null) {
                str3 = str6;
            }
            b0Var.f374853d = str3;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo");
            return b0Var;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo");
            return null;
        }
    }
}
