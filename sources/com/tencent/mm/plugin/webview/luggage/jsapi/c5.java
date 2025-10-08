package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c5 implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f172256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172257b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f172258c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q5 f172259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j4 f172260e;

    public c5(j4 j4Var, Context context, JSONObject jSONObject, String str, q5 q5Var) {
        this.f172260e = j4Var;
        this.f172256a = context;
        this.f172257b = jSONObject;
        this.f172258c = str;
        this.f172259d = q5Var;
    }

    @Override // i40.x
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        this.f172260e.l(this.f172256a, this.f172257b, this.f172258c, i16, i17, intent, this.f172259d);
    }
}
