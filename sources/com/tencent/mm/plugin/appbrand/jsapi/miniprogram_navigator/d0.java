package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f77361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LaunchParcel f77362c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f77363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f77364e;

    public d0(i0 i0Var, com.tencent.mm.plugin.appbrand.y yVar, d dVar, LaunchParcel launchParcel, JSONObject jSONObject) {
        this.f77364e = i0Var;
        this.f77360a = yVar;
        this.f77361b = dVar;
        this.f77362c = launchParcel;
        this.f77363d = jSONObject;
    }

    @Override // a65.a
    public Object call(Object obj) {
        e65.u.a(this.f77364e.c(this.f77360a, this.f77361b, this.f77362c, this.f77363d));
        return null;
    }
}
