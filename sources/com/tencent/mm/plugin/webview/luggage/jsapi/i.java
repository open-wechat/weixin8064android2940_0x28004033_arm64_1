package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.DialogInterface;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f172300d;

    /* renamed from: e */
    public final /* synthetic */ String f172301e;

    /* renamed from: f */
    public final /* synthetic */ String f172302f;

    /* renamed from: g */
    public final /* synthetic */ Context f172303g;

    /* renamed from: h */
    public final /* synthetic */ JSONObject f172304h;

    /* renamed from: i */
    public final /* synthetic */ q5 f172305i;

    /* renamed from: m */
    public final /* synthetic */ l f172306m;

    public i(l lVar, String str, String str2, String str3, Context context, JSONObject jSONObject, q5 q5Var) {
        this.f172306m = lVar;
        this.f172300d = str;
        this.f172301e = str2;
        this.f172302f = str3;
        this.f172303g = context;
        this.f172304h = jSONObject;
        this.f172305i = q5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, this.f172300d, 5, this.f172301e, this.f172302f, 3);
        this.f172306m.g(this.f172303g, this.f172304h, this.f172305i);
        dialogInterface.dismiss();
    }
}
