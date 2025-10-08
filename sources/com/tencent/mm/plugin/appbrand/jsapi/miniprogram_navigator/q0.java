package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.plugin.appbrand.launching.AppBrandPreInitTask;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77401a;

    /* renamed from: b */
    public final /* synthetic */ LaunchParcel f77402b;

    /* renamed from: c */
    public final /* synthetic */ d f77403c;

    /* renamed from: d */
    public final /* synthetic */ JSONObject f77404d;

    public q0(r0 r0Var, com.tencent.mm.plugin.appbrand.y yVar, LaunchParcel launchParcel, d dVar, JSONObject jSONObject) {
        this.f77401a = yVar;
        this.f77402b = launchParcel;
        this.f77403c = dVar;
        this.f77404d = jSONObject;
    }

    @Override // a65.a
    public Object call(Object obj) {
        e65.b bVarC = e65.u.c();
        new AppBrandPreInitTask(this.f77401a.getF139119d(), this.f77402b, new p0(this, bVarC)).D(true).C(false).E();
        return null;
    }
}
