package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.view.View;
import bv4.n0;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import org.json.JSONException;
import org.json.JSONObject;
import yr.a4;

/* loaded from: classes.dex */
public final class a implements a4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f76712a;

    public a(View view) {
        this.f76712a = view;
    }

    @Override // yr.a4
    public final void a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            View view = this.f76712a;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.liteapp.ui.WxaLiteAppBaseView");
            long appUuid = ((WxaLiteAppBaseView) view).getAppUuid();
            m2.j("MicroMsg.JsApiInsertLiteAppView", "johnjh addWeAppDataCallback appuuid:" + appUuid + ", param:" + jSONObject, null);
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).Ad(appUuid, "app.postmessage", jSONObject);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertLiteAppView", e16.toString(), null);
        }
    }
}
