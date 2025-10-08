package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81682d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f81683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81684f;

    public j4(g3 g3Var, String str, JSONObject jSONObject) {
        this.f81684f = g3Var;
        this.f81682d = str;
        this.f81683e = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f81684f.z(this.f81682d, qd.REDIRECT_TO, this.f81683e);
    }
}
