package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
class JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask> CREATOR = new h();

    /* renamed from: f, reason: collision with root package name */
    public final int f76365f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f76366g;

    /* renamed from: h, reason: collision with root package name */
    public String f76367h;

    public JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask(int i16, t8 t8Var) {
        this.f76365f = i16;
        this.f76366g = t8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f76367h = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        try {
            JSONObject jSONObject = new JSONObject(this.f76367h);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray2 != null) {
                int i16 = 0;
                while (i16 < jSONArrayOptJSONArray2.length()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i16);
                    if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("objectDesc")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("media")) != null) {
                        int i17 = 0;
                        for (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("media"); i17 < jSONArrayOptJSONArray.length(); jSONArrayOptJSONArray = jSONArray2) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i17);
                            if (jSONObjectOptJSONObject3 != null) {
                                String strOptString = jSONObjectOptJSONObject3.optString("url");
                                String strOptString2 = jSONObjectOptJSONObject3.optString("thumbUrl");
                                boolean zK0 = x8.K0(strOptString);
                                com.tencent.mm.plugin.appbrand.appstorage.i1 i1Var = com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
                                if (zK0 || strOptString.startsWith("http")) {
                                    jSONArray = jSONArrayOptJSONArray2;
                                    jSONArray2 = jSONArrayOptJSONArray;
                                } else {
                                    zc1.e0 e0Var = new zc1.e0();
                                    jSONArray = jSONArrayOptJSONArray2;
                                    jSONArray2 = jSONArrayOptJSONArray;
                                    if (this.f76366g.getFileSystem().createTempFileFrom(new r6(z7.a(strOptString)), null, false, e0Var) == i1Var) {
                                        jSONObjectOptJSONObject3.put("url", e0Var.f443487a);
                                    }
                                }
                                if (!x8.K0(strOptString2) && !strOptString2.startsWith("http")) {
                                    zc1.e0 e0Var2 = new zc1.e0();
                                    if (this.f76366g.getFileSystem().createTempFileFrom(new r6(z7.a(strOptString2)), null, false, e0Var2) == i1Var) {
                                        jSONObjectOptJSONObject3.put("thumbUrl", e0Var2.f443487a);
                                    }
                                }
                                i17++;
                                jSONArrayOptJSONArray2 = jSONArray;
                            } else {
                                jSONArray = jSONArrayOptJSONArray2;
                                jSONArray2 = jSONArrayOptJSONArray;
                            }
                            i17++;
                            jSONArrayOptJSONArray2 = jSONArray;
                        }
                    }
                    i16++;
                    jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                }
            }
            this.f76367h = jSONObject.toString();
        } catch (Exception e16) {
            String message = e16.getMessage();
            JSONArray jSONArray3 = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errMsg", message);
                jSONObject2.put("errCode", -1);
                jSONObject2.put("data", jSONArray3);
            } catch (Exception unused) {
            }
            this.f76367h = jSONObject2.toString();
        }
        m2.j("MicroMsg.Finder.JsApiFetchSendingAndFailProfileFeed", "runInClientProcess callback, appId[%s], msg[%s], callbackId[%d], isRunning[%b]", this.f76366g.getAppId(), this.f76367h, Integer.valueOf(this.f76365f), Boolean.valueOf(this.f76366g.isRunning()));
        this.f76366g.a(this.f76365f, this.f76367h);
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        ((rd5.t0) rd5.t0.f344539d).h(new i(this), "JsApiFetchSendingAndFailProfileFeed");
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76367h);
    }

    public JsApiFetchSendingAndFailProfileFeed$FetchSendingAndFailProfileFeedTask(Parcel parcel) {
        q(parcel);
    }
}
