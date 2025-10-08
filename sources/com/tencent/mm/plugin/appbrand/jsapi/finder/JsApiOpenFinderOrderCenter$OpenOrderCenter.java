package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiOpenFinderOrderCenter$OpenOrderCenter extends MainProcessTask {
    public static final Parcelable.Creator<JsApiOpenFinderOrderCenter$OpenOrderCenter> CREATOR = new e0();

    /* renamed from: f, reason: collision with root package name */
    public final t8 f76380f;

    /* renamed from: g, reason: collision with root package name */
    public final int f76381g;

    /* renamed from: h, reason: collision with root package name */
    public String f76382h;

    /* renamed from: i, reason: collision with root package name */
    public JSONObject f76383i;

    public JsApiOpenFinderOrderCenter$OpenOrderCenter(t8 t8Var, JSONObject jSONObject, int i16) {
        this.f76380f = t8Var;
        this.f76381g = i16;
        this.f76383i = jSONObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        try {
            this.f76383i = new JSONObject(parcel.readString());
        } catch (JSONException e16) {
            m2.n("MicroMsg.Finder.JsApiOpenFinderOrderCenter", e16, "parseFromParcel", new Object[0]);
            this.f76383i = null;
        }
        this.f76382h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        t8 t8Var = this.f76380f;
        String appId = t8Var.getAppId();
        String str = this.f76382h;
        int i16 = this.f76381g;
        m2.j("MicroMsg.Finder.JsApiOpenFinderOrderCenter", "runInClientProcess callback, appId[%s], msg[%s], callbackId[%d], isRunning[%b]", appId, str, Integer.valueOf(i16), Boolean.valueOf(t8Var.isRunning()));
        t8Var.a(i16, this.f76382h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (this.f76383i == null) {
            m2.e("MicroMsg.Finder.JsApiOpenFinderOrderCenter", "data is null", null);
            return;
        }
        m2.j("MicroMsg.Finder.JsApiOpenFinderOrderCenter", "json:" + this.f76383i, null);
        String appid = this.f76383i.optString("filteringShopAppId");
        String shopName = this.f76383i.optString("filteringShopName");
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(shopName, "shopName");
        Intent intent = new Intent();
        intent.putExtra("FROM_APP_ID", appid);
        intent.putExtra("FROM_SHOP_NAME", shopName);
        ki2.h hVar = ki2.h.f289923a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        hVar.b(context, intent);
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76383i.toString());
        parcel.writeString(this.f76382h);
    }

    public JsApiOpenFinderOrderCenter$OpenOrderCenter(Parcel parcel) {
        q(parcel);
    }
}
