package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f81604e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81605f;

    public h4(g3 g3Var, String str, JSONObject jSONObject) {
        this.f81605f = g3Var;
        this.f81603d = str;
        this.f81604e = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f81605f.z(this.f81603d, qd.NAVIGATE_TO, this.f81604e);
    }
}
