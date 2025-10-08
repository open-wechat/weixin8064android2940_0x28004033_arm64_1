package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Result;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j5 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f313712a;

    public j5(kotlinx.coroutines.q qVar) {
        this.f313712a = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$2$1$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$2$1$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$2$1$1");
        boolean z16 = obj instanceof String;
        kotlinx.coroutines.q qVar = this.f313712a;
        if (!z16) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$2$1$1");
            return;
        }
        try {
            jSONObject = new JSONObject((String) obj);
        } catch (Throwable th6) {
            SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
            SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
            com.tencent.mm.sdk.platformtools.m2.e("FollowRequestHelper", th6.toString(), null);
            jSONObject = null;
        }
        if (jSONObject == null) {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$2$1$1");
            return;
        }
        jSONObject.optString("errMsg");
        String strOptString = jSONObject.optString("respUsername");
        if (i16 == 0 && i17 == 0 && !x8.K0(strOptString)) {
            Result.Companion companion3 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion4 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$2$1$1");
    }
}
