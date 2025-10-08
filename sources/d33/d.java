package d33;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import l23.a0;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import ox.m1;
import ox.y1;

/* loaded from: classes.dex */
public final class d implements y1 {

    /* renamed from: a */
    public final /* synthetic */ e f207788a;

    public d(e eVar) {
        this.f207788a = eVar;
    }

    @Override // ox.y1
    public void a() throws JSONException {
        e eVar = this.f207788a;
        di5.l lVarR = eVar.r();
        a0 a0Var = new a0(new HashMap());
        eVar.m(a0Var);
        a0Var.put("errMsg", "onFail");
        lVarR.invoke(a0Var);
        m2.e("MBJsApiHandleEcsAction", "onFail", null);
    }

    @Override // ox.y1
    public void b(m1 event) {
        kotlin.jvm.internal.o.g(event, "event");
    }

    @Override // ox.y1
    public void c(JSONObject jSONObject) throws JSONException {
        f0 f0Var;
        e eVar = this.f207788a;
        if (jSONObject != null) {
            di5.l lVarR = eVar.r();
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            a0 a0Var = new a0(string);
            eVar.m(a0Var);
            lVarR.invoke(a0Var);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            eVar.r().invoke(eVar.k());
        }
        m2.j("MBJsApiHandleEcsAction", "onSuc: " + jSONObject, null);
    }

    @Override // ox.y1
    public void d(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            e eVar = this.f207788a;
            di5.l lVarR = eVar.r();
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            a0 a0Var = new a0(string);
            eVar.m(a0Var);
            a0Var.put("errMsg", "onFail");
            lVarR.invoke(a0Var);
        }
        m2.e("MBJsApiHandleEcsAction", "onFail: " + jSONObject, null);
    }

    @Override // ox.y1
    public void onCancel() throws JSONException {
        e eVar = this.f207788a;
        di5.l lVarR = eVar.r();
        a0 a0Var = new a0(new HashMap());
        eVar.m(a0Var);
        a0Var.put("errMsg", "onCancel");
        lVarR.invoke(a0Var);
        m2.j("MBJsApiHandleEcsAction", "onCancel", null);
    }
}
