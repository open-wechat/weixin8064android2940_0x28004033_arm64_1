package ib1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.g9;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class p1 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.j f269134a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.j0 f269135b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f269136c;

    public p1(com.tencent.mm.plugin.appbrand.jsapi.j jVar, com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var) {
        this.f269134a = jVar;
        this.f269135b = j0Var;
        this.f269136c = c0Var;
    }

    @Override // f4.a
    public void accept(Object obj) throws JSONException {
        g9 g9Var = (g9) obj;
        com.tencent.mm.plugin.appbrand.jsapi.j jVar = this.f269134a;
        if (jVar != null) {
            com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f269135b;
            j0Var.getClass();
            String str = TextUtils.isEmpty("fail limited use") ? "fail:limited use" : "fail limited use";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 700001);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            jVar.b(j0Var.u(str, jSONObject));
        }
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f269136c;
        c0Var.p(new o1(c0Var, g9Var));
    }
}
