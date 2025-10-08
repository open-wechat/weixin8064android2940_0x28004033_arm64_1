package mf;

import com.tencent.mm.plugin.appbrand.page.ha;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class o extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ b0 f304692d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b0 b0Var) {
        super(4);
        this.f304692d = b0Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException {
        String value = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        String str = (String) obj3;
        String str2 = (String) obj4;
        kotlin.jvm.internal.o.g(value, "value");
        b0 b0Var = this.f304692d;
        b0Var.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("value", value).put("keyCode", (int) (value.length() > 0 ? value.charAt(value.length() - 1) : (char) 0)).put("cursor", iIntValue);
        kotlin.jvm.internal.o.f(jSONObjectPut, "put(...)");
        if (str != null) {
            jSONObjectPut.put("encryptedValue", str);
        }
        if (str2 != null) {
            jSONObjectPut.put("encryptError", str2);
        }
        String string = jSONObjectPut.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        b0Var.evaluateJavascript("(function(){    var focusElement = document.activeElement;    if(focusElement){        if(focusElement.onkeyboardcomplete){            focusElement.onkeyboardcomplete(" + string + ");        }        focusElement.blur();    }})();", k.f304679a);
        ze.c cVar = ze.c.f444400a;
        ha haVar = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar);
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
        ha haVar2 = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar2);
        cVar.a(tVarA, haVar2.b(), new ze.b(0, 0, b0Var.f304634l, new n(b0Var)));
        return oh5.f0.f319900a;
    }
}
