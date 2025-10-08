package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.v9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class b5 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f172238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q5 f172241g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j4 f172242h;

    public b5(j4 j4Var, Context context, JSONObject jSONObject, String str, q5 q5Var) {
        this.f172242h = j4Var;
        this.f172238d = context;
        this.f172239e = jSONObject;
        this.f172240f = str;
        this.f172241g = q5Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) throws JSONException {
        this.f172242h.l(this.f172238d, this.f172239e, this.f172240f, i16, i17, intent, this.f172241g);
    }
}
