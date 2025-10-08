package com.tencent.mm.plugin.appbrand.jsapi.file;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76355d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f76356e;

    /* renamed from: f */
    public final /* synthetic */ int f76357f;

    /* renamed from: g */
    public final /* synthetic */ w1 f76358g;

    public v1(w1 w1Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f76358g = w1Var;
        this.f76355d = lVar;
        this.f76356e = jSONObject;
        this.f76357f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76355d;
        if (lVar.isRunning()) {
            com.tencent.mm.plugin.appbrand.jsapi.i0 i0VarC = w1.C(lVar, this.f76356e);
            w1 w1Var = this.f76358g;
            int i16 = this.f76357f;
            Map map = i0VarC.f76510a;
            f51.d dVar = i0VarC.f76512c;
            if (dVar != null) {
                lVar.a(i16, w1Var.p(null, dVar, map));
            } else {
                lVar.a(i16, w1Var.r(i0VarC.f76511b, map));
            }
        }
    }
}
