package vb1;

import com.tencent.mm.plugin.appbrand.page.o5;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f380782d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(0);
        this.f380782d = yVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        y yVar = this.f380782d;
        Object value = ((oh5.n) yVar.f380794n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        JSONObject jSONObject = ((h21.r) value).f258346e;
        JSONObject jSONObjectA = jSONObject != null ? je.e.a(jSONObject) : new JSONObject();
        o5 o5Var = yVar.f380793m;
        if (o5Var == null) {
            kotlin.jvm.internal.o.o("scriptInjectConfig");
            throw null;
        }
        jSONObjectA.put("isLazyLoad", o5Var.a());
        JSONObject jSONObject2 = new JSONObject();
        String str = yVar.f380786f;
        if (str == null) {
            kotlin.jvm.internal.o.o("appId");
            throw null;
        }
        jSONObject2.put("appId", str);
        jSONObject2.put("nickname", yVar.e().f258266d);
        jSONObject2.put("icon", yVar.e().f258268f);
        jSONObjectA.put("accountInfo", jSONObject2);
        return jSONObjectA;
    }
}
