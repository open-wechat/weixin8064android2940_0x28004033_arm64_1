package on3;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f321132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(s sVar) {
        super(2);
        this.f321132d = sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        long jLongValue = ((Number) obj).longValue();
        String ocrResult = (String) obj2;
        kotlin.jvm.internal.o.g(ocrResult, "ocrResult");
        s sVar = this.f321132d;
        sVar.getClass();
        m2.j("MicroMsg.AiScanImageSceneUploader", "onLocalOcrSuccess session: " + jLongValue + ", localOcrResult: " + ocrResult, null);
        xm3.p pVar = new xm3.p();
        pVar.f425356a = 3;
        pVar.f425357b = jLongValue;
        pVar.f425358c = true;
        pVar.f425359d = 0;
        pVar.f425360e = 0;
        pVar.f425361f = "";
        oh5.g gVar = qn3.d.f338224a;
        String reqKey = "local_" + System.currentTimeMillis();
        pVar.f425363h = reqKey;
        kotlin.jvm.internal.o.f(reqKey, "reqKey");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", ocrResult);
        jSONObject.put("req_key", reqKey);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        pVar.f425367l = string;
        pVar.f425368m = ocrResult.length() == 0;
        pVar.f425369n = 1;
        sVar.d(jLongValue, pVar, new o(pVar));
        return f0.f319900a;
    }
}
