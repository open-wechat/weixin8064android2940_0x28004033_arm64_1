package nr3;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.net.URLEncoder;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v5 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f313891a = new LinkedList();

    public static v5 b() {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper$AdDelReqBuilder");
        v5 v5Var = new v5();
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper$AdDelReqBuilder");
        return v5Var;
    }

    public v5 a(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("appendDelLogItem", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper$AdDelReqBuilder");
        try {
            wq4.e3 e3Var = new wq4.e3();
            e3Var.f397871d = 13298;
            e3Var.f397873f = System.currentTimeMillis() / 1000;
            String str3 = (TextUtils.isEmpty(str) ? "" : URLEncoder.encode(str, rv.f32703b)) + "," + i16 + "," + i17 + "," + str2;
            e3Var.f397872e = new com.tencent.mm.protobuf.g(str3.getBytes());
            this.f313891a.add(e3Var);
            com.tencent.mm.sdk.platformtools.m2.j("SnsAdLogItemReportHelper", "add logItem:".concat(str3), null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdLogItemReportHelper", "appendDelLogItem, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("appendDelLogItem", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper$AdDelReqBuilder");
        return this;
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper$AdDelReqBuilder");
        w5.a(this.f313891a);
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.helper.SnsAdLogItemReportHelper$AdDelReqBuilder");
    }
}
