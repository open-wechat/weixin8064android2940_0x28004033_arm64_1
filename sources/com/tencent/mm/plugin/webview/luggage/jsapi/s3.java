package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class s3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f172420d;

    /* renamed from: e */
    public final /* synthetic */ long f172421e;

    /* renamed from: f */
    public final /* synthetic */ q5 f172422f;

    /* renamed from: g */
    public final /* synthetic */ v3 f172423g;

    public s3(v3 v3Var, JSONObject jSONObject, long j16, q5 q5Var) {
        this.f172423g = v3Var;
        this.f172420d = jSONObject;
        this.f172421e = j16;
        this.f172422f = q5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f172423g.g(this.f172420d, this.f172421e, this.f172422f);
        dialogInterface.dismiss();
    }
}
