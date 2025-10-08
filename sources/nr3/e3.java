package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f313604d;

    public e3(String str) {
        this.f313604d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f313604d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper$1");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("AdPassThroughInfoHelper", "start send get http req to dest IPv4, url is " + str, null);
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            SnsMethodCalculate.markStartTimeMs("reportStartReqToDestIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1612, 40);
            SnsMethodCalculate.markEndTimeMs("reportStartReqToDestIPv4", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
            vk4.e eVarE = vk4.f.e(str, null, null);
            if (eVarE == null) {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                SnsMethodCalculate.markStartTimeMs("reportReqToDestIPv4Fail", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                g0Var.y(1612, 42);
                SnsMethodCalculate.markEndTimeMs("reportReqToDestIPv4Fail", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", "not receive http response, url is " + str, null);
            } else if (eVarE.f383993a == 200) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                SnsMethodCalculate.markStartTimeMs("reportReqToDestIPv4Success", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                g0Var.y(1612, 41);
                SnsMethodCalculate.markEndTimeMs("reportReqToDestIPv4Success", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                com.tencent.mm.sdk.platformtools.m2.j("AdPassThroughInfoHelper", "get http response success, url is " + str, null);
            } else {
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                SnsMethodCalculate.markStartTimeMs("reportReqToDestIPv4Fail", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                g0Var.y(1612, 42);
                SnsMethodCalculate.markEndTimeMs("reportReqToDestIPv4Fail", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper");
                com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", "get http response failed, url is " + str + ", statusCode is " + eVarE.f383993a, null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdPassThroughInfoHelper", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.helper.AdPassThroughInfoHelper$1");
    }
}
