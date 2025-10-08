package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class l0 {

    /* renamed from: a, reason: collision with root package name */
    public String f374977a;

    /* renamed from: b, reason: collision with root package name */
    public String f374978b;

    public static l0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadFinderProfile");
        if (bv3.b0.c(map) || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadFinderProfile");
            return null;
        }
        try {
            l0 l0Var = new l0();
            String str2 = (String) map.get(str + ".finderUsername");
            boolean z16 = x8.f182599a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            l0Var.f374977a = str2;
            String str4 = (String) map.get(str + ".exportId");
            if (str4 != null) {
                str3 = str4;
            }
            l0Var.f374978b = str3;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadFinderProfile");
            return l0Var;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdHeadFinderProfile");
            return null;
        }
    }
}
