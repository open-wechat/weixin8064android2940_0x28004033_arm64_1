package b03;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ String f10566d;

    /* renamed from: e */
    public final /* synthetic */ e f10567e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, e eVar) {
        super(3);
        this.f10566d = str;
        this.f10567e = eVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
        String str = (String) obj;
        int iIntValue = ((Number) obj3).intValue();
        e eVar = this.f10567e;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ret", Integer.valueOf(iIntValue));
            jSONObject.putOpt("url", str);
            jSONObject.putOpt("requestId", this.f10566d);
            eVar.f134947f.d(jSONObject, false);
        } catch (JSONException e16) {
            m2.n("LiteAppJsApiGetFinderLivePreviewUrl", e16, "", new Object[0]);
            eVar.f134947f.a("fail");
        }
        return f0.f319900a;
    }
}
