package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f81598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f81599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f81600f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ eb1.k f81601g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g3 f81602h;

    public h3(g3 g3Var, int i16, String str, JSONObject jSONObject, eb1.k kVar) {
        this.f81602h = g3Var;
        this.f81598d = i16;
        this.f81599e = str;
        this.f81600f = jSONObject;
        this.f81601g = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g3.f(this.f81602h, this.f81598d, this.f81599e, this.f81600f, this.f81601g);
    }
}
