package kc;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ic.d f288295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ic.d dVar) {
        super(2);
        this.f288295d = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        m2.j("WeixinPayService.JumpRemindImpl", "jumpRemind interruptCallback, isAgree: " + zBooleanValue + ", path: " + str, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", "interrupt");
        jSONObject.put("isAgree", zBooleanValue);
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, str);
        this.f288295d.a(d.f288290a.h(jSONObject, "ok"), false, false);
        return f0.f319900a;
    }
}
