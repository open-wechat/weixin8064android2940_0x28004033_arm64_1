package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Context;
import ib1.e1;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f75880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f75881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q0 f75882g;

    public p0(q0 q0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f75882g = q0Var;
        this.f75879d = lVar;
        this.f75880e = jSONObject;
        this.f75881f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75879d;
        e1.a(lVar.getAppId(), new o0(this));
        Context context = lVar.getContext();
        if (context == null || !(context instanceof Activity)) {
            lVar.a(this.f75881f, this.f75882g.o("fail:internal error invalid android context"));
        } else if (ue.u.a((Activity) context, this.f75879d, "android.permission.READ_CONTACTS", 48, "", "")) {
            e1.c(lVar.getAppId());
        }
    }
}
