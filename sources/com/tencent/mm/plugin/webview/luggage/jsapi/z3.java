package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Bitmap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class z3 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f172499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f172500b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f172501c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172504f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q5 f172505g;

    public z3(w3 w3Var, ProgressDialog progressDialog, Context context, String str, String str2, JSONObject jSONObject, String str3, q5 q5Var) {
        this.f172499a = progressDialog;
        this.f172500b = context;
        this.f172501c = str;
        this.f172502d = str2;
        this.f172503e = jSONObject;
        this.f172504f = str3;
        this.f172505g = q5Var;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        ProgressDialog progressDialog = this.f172499a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        nj4.y.a(this.f172500b, this.f172501c, this.f172502d, this.f172503e, this.f172504f);
        this.f172505g.a(null, null);
    }
}
