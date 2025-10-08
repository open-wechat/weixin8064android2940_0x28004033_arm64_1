package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gx.v1;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public class JsApiCancelDownloadTaskForNative$CancelDownloadTask extends MainProcessTask {

    /* renamed from: f, reason: collision with root package name */
    public JSONArray f74381f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.f f74382g;

    /* renamed from: h, reason: collision with root package name */
    public final t8 f74383h;

    /* renamed from: i, reason: collision with root package name */
    public final int f74384i;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        String string = parcel.readString();
        if (string != null) {
            try {
                this.f74381f = new JSONArray(string);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiCancelDownloadTaskForNative", "parseFromParcel: " + e16.getMessage(), null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        m2.j("MicroMsg.JsApiCancelDownloadTaskForNative", "cancelDownloadTask client: [" + this.f74381f + "]", null);
        this.f74383h.a(this.f74384i, this.f74382g.o("ok"));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        m2.j("MicroMsg.JsApiCancelDownloadTaskForNative", "cancelDownloadTask main: [" + this.f74381f + "]", null);
        JSONArray jSONArray = this.f74381f;
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i16 = 0; i16 < this.f74381f.length(); i16++) {
                long jOptLong = this.f74381f.optLong(i16);
                ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
                if (aVarC == null || aVarC.field_status != 3) {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.r0.i().t(jOptLong);
                } else {
                    m2.j("MicroMsg.JsApiCancelDownloadTaskForNative", "canceldownloadtask, path: %s", aVarC.field_filePath);
                    w6.h(aVarC.field_filePath);
                    hx.q1 q1Var = (hx.q1) bv4.n0.c(hx.q1.class);
                    String str = aVarC.field_downloadUrl;
                    ((gx.p1) q1Var).getClass();
                    com.tencent.mm.plugin.downloader.model.m0.j(str);
                }
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        JSONArray jSONArray = this.f74381f;
        parcel.writeString(jSONArray != null ? jSONArray.toString() : null);
    }

    public JsApiCancelDownloadTaskForNative$CancelDownloadTask(JSONArray jSONArray, com.tencent.mm.plugin.appbrand.jsapi.f fVar, t8 t8Var, int i16) {
        this.f74381f = jSONArray;
        this.f74382g = fVar;
        this.f74383h = t8Var;
        this.f74384i = i16;
        m2.j("MicroMsg.JsApiCancelDownloadTaskForNative", "cancelDownloadTask: [" + jSONArray + "]", null);
    }

    private JsApiCancelDownloadTaskForNative$CancelDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
