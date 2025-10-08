package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;

/* loaded from: classes6.dex */
class JsApiGetLocalLiveInfo$GetLocalLiveInfoTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetLocalLiveInfo$GetLocalLiveInfoTask> CREATOR = new r();

    /* renamed from: f, reason: collision with root package name */
    public final t8 f76372f;

    /* renamed from: g, reason: collision with root package name */
    public final int f76373g;

    /* renamed from: h, reason: collision with root package name */
    public String f76374h;

    public JsApiGetLocalLiveInfo$GetLocalLiveInfoTask(t8 t8Var, int i16) {
        this.f76372f = t8Var;
        this.f76373g = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76374h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        t8 t8Var = this.f76372f;
        String appId = t8Var.getAppId();
        String str = this.f76374h;
        int i16 = this.f76373g;
        m2.j("JsApiGetLocalLiveInfo", "runInClientProcess callback, appId[%s], msg[%s], callbackId[%d], isRunning[%b]", appId, str, Integer.valueOf(i16), Boolean.valueOf(t8Var.isRunning()));
        t8Var.a(i16, this.f76374h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws JSONException {
        boolean z16 = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd() || ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ce();
        boolean zXd = ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd();
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        ei0.v0 v0Var = nc.f334685c;
        boolean z17 = v0Var != null && v0Var.V();
        m2.j("JsApiGetLocalLiveInfo", "get hasLive = %s, isAnchor = %s, isLinkMic = %s", Boolean.valueOf(z16), Boolean.valueOf(zXd), Boolean.valueOf(z17));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hasLive", z16);
            jSONObject.put("isAnchor", zXd);
            jSONObject.put("isConnectingMic", z17);
            this.f76374h = a.a("", 0, jSONObject);
        } catch (Exception e16) {
            m2.n("JsApiGetLocalLiveInfo", e16, "make ret failed", new Object[0]);
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76374h);
    }

    public JsApiGetLocalLiveInfo$GetLocalLiveInfoTask(Parcel parcel) {
        q(parcel);
    }
}
