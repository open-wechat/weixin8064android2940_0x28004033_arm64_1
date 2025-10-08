package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h5 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f313676a;

    public h5(kotlinx.coroutines.q qVar) {
        this.f313676a = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$getFinderFollowStatus$2$1");
        Result.Companion companion = Result.INSTANCE;
        SnsMethodCalculate.markStartTimeMs("access$parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        SnsMethodCalculate.markStartTimeMs("parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        boolean z16 = false;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("FollowRequestHelper", "parseAdFinderIsFollowedData, ret=" + obj, null);
            String str = obj instanceof String ? (String) obj : null;
            boolean z17 = true;
            if (str == null || str.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("FollowRequestHelper", "parseAdFinderIsFollowedData, null!", null);
                SnsMethodCalculate.markEndTimeMs("parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
            } else {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optInt("followType") != 1) {
                    SnsMethodCalculate.markEndTimeMs("parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
                } else {
                    int iOptInt = jSONObject.optInt("errCode");
                    if (iOptInt != 0) {
                        com.tencent.mm.sdk.platformtools.m2.s("FollowRequestHelper", "parseAdFinderIsFollowedData, err! " + iOptInt, null);
                        SnsMethodCalculate.markEndTimeMs("parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
                    } else {
                        if (jSONObject.optInt("followFlg") == 0) {
                            z17 = false;
                        }
                        SnsMethodCalculate.markEndTimeMs("parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
                        z16 = z17;
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("FollowRequestHelper", "parseAdFinderIsFollowedData, exp=" + th6, null);
            SnsMethodCalculate.markEndTimeMs("parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$parseAdFinderIsFollowedData", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
        ((kotlinx.coroutines.r) this.f313676a).resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$getFinderFollowStatus$2$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$getFinderFollowStatus$2$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$getFinderFollowStatus$2$1");
    }
}
