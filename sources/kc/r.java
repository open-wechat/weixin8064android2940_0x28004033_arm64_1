package kc;

import com.tencent.kinda.framework.module.impl.KindaJSEvent;
import com.tencent.kinda.gen.KindaJSEventType;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class r implements KindaJSEvent.KindaJsEventDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f288310a;

    public r(di5.p pVar) {
        this.f288310a = pVar;
    }

    @Override // com.tencent.kinda.gen.KJSEvent
    public void kindaCloseWebViewImpl(boolean z16, VoidCallback completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
    }

    @Override // com.tencent.kinda.gen.KJSEvent
    public void kindaEndWithResult(String result, HashMap extraInfo) throws JSONException {
        kotlin.jvm.internal.o.g(result, "result");
        kotlin.jvm.internal.o.g(extraInfo, "extraInfo");
        m2.j("MicroMsg.WeixinPayService.StartKindaUseCaseImpl", "kindaEndWithResult: %s", result);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", new JSONObject(result));
        } catch (JSONException unused) {
            jSONObject.put("result", result);
        }
        for (Map.Entry entry : extraInfo.entrySet()) {
            try {
                try {
                    jSONObject.put((String) entry.getKey(), new JSONObject((String) entry.getValue()));
                } catch (JSONException unused2) {
                    jSONObject.put((String) entry.getKey(), new JSONArray((String) entry.getValue()));
                }
            } catch (JSONException unused3) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        this.f288310a.invoke(c.i(d.f288290a, jSONObject, null, 2, null), Boolean.TRUE);
    }

    @Override // com.tencent.kinda.gen.KJSEvent
    public KindaJSEventType kindaGetType() {
        return KindaJSEventType.LITEAPP;
    }
}
