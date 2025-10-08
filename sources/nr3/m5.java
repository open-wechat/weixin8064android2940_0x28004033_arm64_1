package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m5 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f313762a;

    public m5(kotlinx.coroutines.q qVar) {
        this.f313762a = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2$1$2");
        Result.Companion companion = Result.INSTANCE;
        SnsMethodCalculate.markStartTimeMs("access$parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        SnsMethodCalculate.markStartTimeMs("parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        boolean z16 = false;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FollowRequestHelper", "parseAdFinderFollowResult, ret=" + obj, null);
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("FollowRequestHelper", "parseAdFinderFollowResult, null!", null);
                SnsMethodCalculate.markEndTimeMs("parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
            } else {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("followType") != 2) {
                    SnsMethodCalculate.markEndTimeMs("parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
                } else {
                    boolean zOptBoolean = jSONObject.optBoolean("followRet");
                    SnsMethodCalculate.markEndTimeMs("parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
                    z16 = zOptBoolean;
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FollowRequestHelper", "parseAdFinderFollowResult, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$parseAdFinderFollowResult", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        ((kotlinx.coroutines.r) this.f313762a).resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2$1$2");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2$1$2");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$2$1$2");
    }
}
