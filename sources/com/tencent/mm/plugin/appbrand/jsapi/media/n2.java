package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77093d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f77094e;

    /* renamed from: f */
    public final /* synthetic */ int f77095f;

    /* renamed from: g */
    public final /* synthetic */ Context f77096g;

    /* renamed from: h */
    public final /* synthetic */ c3 f77097h;

    public n2(c3 c3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, Context context) {
        this.f77097h = c3Var;
        this.f77093d = lVar;
        this.f77094e = jSONObject;
        this.f77095f = i16;
        this.f77096g = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context f139119d = this.f77093d.getF139119d();
        l2 l2Var = new l2(this);
        m2 m2Var = new m2(this);
        c3 c3Var = this.f77097h;
        c3Var.getClass();
        com.tencent.mm.ui.tools.m5 m5Var = new com.tencent.mm.ui.tools.m5(f139119d);
        m5Var.f197254e.A = new p2(c3Var, m2Var);
        m5Var.a(null, new q2(c3Var, f139119d), l2Var, new r2(c3Var, m2Var));
    }
}
