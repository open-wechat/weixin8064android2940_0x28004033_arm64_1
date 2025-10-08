package kc1;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.t8;
import defpackage.ChangeTranslateLanguageEventListenerProxy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w extends u {

    /* renamed from: i, reason: collision with root package name */
    public i f288366i;

    @Override // kc1.u, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(t8 t8Var, JSONObject jSONObject, int i16) throws JSONException {
        super.A(t8Var, jSONObject, i16);
        if (this.f288366i != null || t8Var == null) {
            return;
        }
        i iVar = new i();
        this.f288366i = iVar;
        defpackage.q qVar = iVar.f288341a;
        if (qVar != null) {
            ChangeTranslateLanguageEventListenerProxy.f7d.b(qVar);
        }
        h hVar = new h(t8Var);
        iVar.f288341a = hVar;
        ChangeTranslateLanguageEventListenerProxy.f7d.a(hVar);
        AppBrandRuntime runtime = t8Var.getRuntime();
        if (runtime != null) {
            runtime.I.add(new v(this));
        }
    }
}
