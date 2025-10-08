package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiWriteCommData$WriteCommDataTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiWriteCommData$WriteCommDataTask> CREATOR = new ke();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f74232f;

    /* renamed from: g, reason: collision with root package name */
    public final l f74233g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74234h;

    /* renamed from: i, reason: collision with root package name */
    public String f74235i;

    /* renamed from: m, reason: collision with root package name */
    public String f74236m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f74237n;

    /* renamed from: o, reason: collision with root package name */
    public String f74238o;

    public JsApiWriteCommData$WriteCommDataTask(j0 j0Var, l lVar, int i16, JSONObject jSONObject) {
        this.f74232f = j0Var;
        this.f74233g = lVar;
        this.f74234h = i16;
        this.f74235i = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        this.f74236m = jSONObject.optString("data");
        this.f74237n = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74235i = parcel.readString();
        this.f74236m = parcel.readString();
        this.f74237n = parcel.readInt() == 1;
        this.f74238o = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        boolean z16 = this.f74237n;
        j0 j0Var = this.f74232f;
        int i16 = this.f74234h;
        l lVar = this.f74233g;
        if (z16) {
            lVar.a(i16, j0Var.o(com.tencent.mm.sdk.platformtools.x8.K0(this.f74238o) ? "fail" : String.format("fail:%s", this.f74238o)));
        } else {
            lVar.a(i16, j0Var.o("ok"));
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f74235i)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiWriteCommData", "packageName nil", null);
        } else {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            this.f74237n = !context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.f181961b + "_comm_preferences", 0).edit().putString(this.f74235i, this.f74236m).commit();
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74235i);
        parcel.writeString(this.f74236m);
        parcel.writeInt(this.f74237n ? 1 : 0);
        parcel.writeString(this.f74238o);
    }

    public JsApiWriteCommData$WriteCommDataTask(Parcel parcel) {
        q(parcel);
    }
}
