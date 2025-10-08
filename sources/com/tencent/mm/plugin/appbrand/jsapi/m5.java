package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class m5 extends h {

    /* renamed from: e */
    public l f76778e;

    /* renamed from: f */
    public String f76779f;

    /* renamed from: g */
    public Map f76780g;

    /* renamed from: h */
    public int f76781h;

    public final void l(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        if (c0Var == this.f76778e.getF139120e()) {
            this.f76778e.e(k(), o(), this.f76781h);
        } else {
            se.a(c0Var, k(), o(), this.f76781h, 0);
        }
    }

    public void m() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        l lVar = this.f76778e;
        if (lVar == null || !lVar.isRunning()) {
            return;
        }
        n(this.f76778e.getF139120e());
    }

    public void n(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        l lVar = this.f76778e;
        if (lVar == null) {
            return;
        }
        if (c0Var == null) {
            c0Var = lVar.getF139120e();
        }
        if (this.f76778e.c(k(), c0Var)) {
            k interceptor = this.f76778e.getInterceptor();
            if (interceptor == null) {
                l(c0Var);
            } else {
                interceptor.b(this, c0Var, new l5(this, c0Var));
            }
        }
    }

    public String o() {
        String str = this.f76779f;
        if (str != null) {
            return str;
        }
        Map map = this.f76780g;
        if (map == null) {
            return null;
        }
        ue.f.d(map);
        return new JSONObject(this.f76780g).toString();
    }

    public m5 p(l lVar) {
        if (lVar == null) {
            return this;
        }
        this.f76778e = lVar;
        this.f76781h = 0;
        return this;
    }

    public m5 q(l lVar, int i16) {
        p(lVar);
        this.f76781h = i16;
        return this;
    }

    public m5 r(String str) {
        this.f76779f = str;
        return this;
    }

    public m5 s(String str, Object obj) {
        if (this.f76780g == null) {
            this.f76780g = new HashMap();
        }
        this.f76780g.put(str, obj);
        return this;
    }

    public m5 t(Map map) {
        if (map == null) {
            return this;
        }
        ue.f.d(map);
        this.f76780g = map;
        return this;
    }
}
