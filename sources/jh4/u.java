package jh4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes6.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f280096d;

    /* renamed from: e */
    public final /* synthetic */ String f280097e;

    /* renamed from: f */
    public final /* synthetic */ Map f280098f;

    /* renamed from: g */
    public final /* synthetic */ String f280099g;

    /* renamed from: h */
    public final /* synthetic */ v f280100h;

    /* renamed from: i */
    public final /* synthetic */ String f280101i;

    public u(h0 h0Var, String str, Map map, String str2, v vVar, String str3) {
        this.f280096d = h0Var;
        this.f280097e = str;
        this.f280098f = map;
        this.f280099g = str2;
        this.f280100h = vVar;
        this.f280101i = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String upperCase = ((String) this.f280096d.f292782d).toUpperCase();
        kotlin.jvm.internal.o.f(upperCase, "toUpperCase(...)");
        boolean zB = kotlin.jvm.internal.o.b(upperCase, "POST");
        String str = this.f280099g;
        Map map = this.f280098f;
        String str2 = this.f280097e;
        vk4.e eVarF = zB ? vk4.f.f(str2, map, str) : vk4.f.e(str2, map, str);
        v vVar = this.f280100h;
        if (eVarF == null) {
            m2.s(vVar.f280077c, "request response is null, return", null);
            c.v((c) vVar.f280076b, this.f280101i, "fail:response is null", null, 4, null);
            return;
        }
        String str3 = vVar.f280077c;
        Object[] objArr = new Object[2];
        boolean z16 = false;
        objArr[0] = Integer.valueOf(eVarF.f383993a);
        Map header = eVarF.f383994b;
        objArr[1] = Integer.valueOf(header != null ? ((HashMap) header).size() : 0);
        m2.j(str3, "request response statusCode:%d, header.size:%d", objArr);
        String str4 = vVar.f280077c;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("statusCode", eVarF.f383993a);
        jSONObject.put("data", eVarF.f383995c);
        if (header != null) {
            if (header != null && (!((HashMap) header).isEmpty())) {
                z16 = true;
            }
            if (z16) {
                vk4.f.g(header);
                kotlin.jvm.internal.o.f(header, "header");
                jSONObject.put("header", new JSONObject(c1.q(header)));
            }
        }
        m2.j(vVar.f280077c, "request success", null);
        c cVar = (c) vVar.f280076b;
        String str5 = this.f280101i;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        c.v(cVar, str5, string, null, 4, null);
    }
}
