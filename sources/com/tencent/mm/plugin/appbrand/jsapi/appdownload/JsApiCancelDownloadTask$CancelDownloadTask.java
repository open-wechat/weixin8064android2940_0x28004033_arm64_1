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
class JsApiCancelDownloadTask$CancelDownloadTask extends MainProcessTask {

    /* renamed from: f, reason: collision with root package name */
    public JSONArray f74377f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.f f74378g;

    /* renamed from: h, reason: collision with root package name */
    public final t8 f74379h;

    /* renamed from: i, reason: collision with root package name */
    public final int f74380i;

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        String string = parcel.readString();
        if (string != null) {
            try {
                this.f74377f = new JSONArray(string);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiCancelDownloadTask", "parseFromParcel: " + e16.getMessage(), null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        this.f74379h.a(this.f74380i, this.f74378g.o("ok"));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        JSONArray jSONArray = this.f74377f;
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i16 = 0; i16 < this.f74377f.length(); i16++) {
                long jOptLong = this.f74377f.optLong(i16);
                ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
                if (aVarC == null || aVarC.field_status != 3) {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    com.tencent.mm.plugin.downloader.model.r0.i().t(jOptLong);
                } else {
                    m2.j("MicroMsg.JsApiCancelDownloadTask", "canceldownloadtask, path: %s", aVarC.field_filePath);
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
        JSONArray jSONArray = this.f74377f;
        parcel.writeString(jSONArray != null ? jSONArray.toString() : null);
    }

    public JsApiCancelDownloadTask$CancelDownloadTask(JSONArray jSONArray, com.tencent.mm.plugin.appbrand.jsapi.f fVar, t8 t8Var, int i16) {
        this.f74377f = jSONArray;
        this.f74378g = fVar;
        this.f74379h = t8Var;
        this.f74380i = i16;
    }

    private JsApiCancelDownloadTask$CancelDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
