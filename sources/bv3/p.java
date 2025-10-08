package bv3;

import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uu3.v2;

/* loaded from: classes4.dex */
public abstract class p {
    public static final boolean a(SnsInfo snsInfo) {
        JSONObject jSONObjectOptJSONObject;
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("enableAdTextClickableByTemplate", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        JSONObject jSONObjectC = v2.f376047a.c((snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adDynamicInfo);
        JSONArray jSONArrayOptJSONArray = (jSONObjectC == null || (jSONObjectOptJSONObject = jSONObjectC.optJSONObject("ad-template-extra-info")) == null) ? null : jSONObjectOptJSONObject.optJSONArray("ad-normal-clickable-areas");
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        if (jSONArrayOptJSONArray != null) {
            ys4.c.d(jSONArrayOptJSONArray, new o(c0Var));
        }
        m2.j("AdExprUtil", "enableAdTextClickableByTemplate " + c0Var.f292771d, null);
        boolean z16 = c0Var.f292771d;
        SnsMethodCalculate.markEndTimeMs("enableAdTextClickableByTemplate", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        return z16;
    }

    public static final boolean b(int i16, ADInfo aDInfo) throws JSONException {
        Integer numG;
        JSONArray jSONArrayOptJSONArray;
        SnsMethodCalculate.markStartTimeMs("enableExpr", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        if (aDInfo == null) {
            SnsMethodCalculate.markEndTimeMs("enableExpr", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
            return false;
        }
        Integer numValueOf = Integer.valueOf(i16);
        SnsMethodCalculate.markStartTimeMs("getExprValue", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        String str = null;
        if (numValueOf != null) {
            numValueOf.intValue();
            m2.j("AdExprUtil", "try get expId = " + numValueOf, null);
            JSONObject jSONObject = aDInfo.adExpParams;
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("exp_para")) != null) {
                int i17 = 0;
                while (true) {
                    if (!(i17 < jSONArrayOptJSONArray.length())) {
                        break;
                    }
                    Object obj = jSONArrayOptJSONArray.get(i17);
                    i17++;
                    if (obj instanceof JSONObject) {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        if (kotlin.jvm.internal.o.b("" + numValueOf, jSONObject2.optString("exp_id"))) {
                            String strOptString = jSONObject2.optString("exp_value");
                            m2.j("AdExprUtil", "expId = " + numValueOf + "  value = " + strOptString, null);
                            SnsMethodCalculate.markEndTimeMs("getExprValue", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
                            str = strOptString;
                            break;
                        }
                    }
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("getExprValue", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("getExprValue", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        }
        boolean z16 = ((str == null || (numG = wk5.h0.g(str)) == null) ? 0 : numG.intValue()) > 0;
        SnsMethodCalculate.markEndTimeMs("enableExpr", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        return z16;
    }

    public static final boolean c(SnsInfo snsInfo) {
        Object objM311constructorimpl;
        SnsMethodCalculate.markStartTimeMs("hasAdEndCover", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        if (snsInfo == null) {
            m2.s("AdExprUtil", "the sns info is null, there is no end cover.", null);
            SnsMethodCalculate.markEndTimeMs("hasAdEndCover", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            v2 v2Var = v2.f376047a;
            ADXml adXml = snsInfo.getAdXml();
            JSONObject jSONObjectC = v2Var.c(adXml != null ? adXml.adDynamicInfo : null);
            JSONObject jSONObjectOptJSONObject = jSONObjectC != null ? jSONObjectC.optJSONObject("ad-template-extra-info") : null;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("ad-has-end-cover") : false));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            pw3.p.c("catching_tag", Result.m314exceptionOrNullimpl(objM311constructorimpl));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        Boolean bool = (Boolean) objM311constructorimpl;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        m2.j("AdExprUtil", "the ad-has-end-cover node value is " + zBooleanValue, null);
        SnsMethodCalculate.markEndTimeMs("hasAdEndCover", "com.tencent.mm.plugin.sns.ad.utils.AdExprUtilKt");
        return zBooleanValue;
    }
}
