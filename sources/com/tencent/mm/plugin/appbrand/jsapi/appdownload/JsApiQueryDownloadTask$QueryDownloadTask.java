package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gx.v1;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class JsApiQueryDownloadTask$QueryDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiQueryDownloadTask$QueryDownloadTask> CREATOR = new k1();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74437f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74438g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74439h;

    /* renamed from: i, reason: collision with root package name */
    public long f74440i;

    /* renamed from: m, reason: collision with root package name */
    public JSONArray f74441m;

    /* renamed from: n, reason: collision with root package name */
    public JSONArray f74442n;

    /* renamed from: o, reason: collision with root package name */
    public JSONArray f74443o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f74444p;

    /* renamed from: q, reason: collision with root package name */
    public String f74445q;

    /* renamed from: r, reason: collision with root package name */
    public String f74446r;

    /* renamed from: s, reason: collision with root package name */
    public long f74447s;

    public JsApiQueryDownloadTask$QueryDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74437f = j0Var;
        this.f74438g = t8Var;
        this.f74439h = i16;
        this.f74440i = jSONObject.optLong("downloadId");
        this.f74441m = jSONObject.optJSONArray("downloadIdArray");
        this.f74442n = jSONObject.optJSONArray("appIdArray");
        this.f74444p = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74440i = parcel.readLong();
        this.f74444p = parcel.readInt() == 1;
        this.f74445q = parcel.readString();
        this.f74446r = parcel.readString();
        this.f74447s = parcel.readLong();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        if (string != null) {
            try {
                this.f74441m = new JSONArray(string);
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiQueryDownloadTask", e16, "", new Object[0]);
                return;
            }
        }
        if (string2 != null) {
            this.f74442n = new JSONArray(string2);
        }
        if (string3 != null) {
            this.f74443o = new JSONArray(string3);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f74444p;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74437f;
        int i16 = this.f74439h;
        t8 t8Var = this.f74438g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74445q) ? "fail" : String.format("fail:%s", this.f74445q)));
            return;
        }
        HashMap map = new HashMap();
        JSONArray jSONArray = this.f74443o;
        if (jSONArray != null) {
            map.put("result", jSONArray);
        } else {
            map.put("downloadId", Long.valueOf(this.f74440i));
            map.put("state", this.f74446r);
            map.put("progress", Long.valueOf(this.f74447s));
        }
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws JSONException {
        int i16;
        int i17;
        m2.j("MicroMsg.JsApiQueryDownloadTask", "doQueryDownloadTask, downloadId = %d", Long.valueOf(this.f74440i));
        JSONArray jSONArray = this.f74441m;
        if (jSONArray == null || jSONArray.length() <= 0) {
            JSONArray jSONArray2 = this.f74442n;
            if (jSONArray2 != null && jSONArray2.length() > 0) {
                this.f74443o = new JSONArray();
                for (int i18 = 0; i18 < this.f74442n.length(); i18++) {
                    String strOptString = this.f74442n.optString(i18);
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(strOptString);
                    JSONArray jSONArray3 = this.f74443o;
                    JSONObject jSONObjectX = x(fileDownloadTaskInfoQ);
                    try {
                        jSONObjectX.put("appId", strOptString);
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.JsApiQueryDownloadTask", e16.getMessage(), null);
                    }
                    jSONArray3.put(jSONObjectX);
                }
                this.f74444p = false;
            } else if (this.f74440i <= 0) {
                this.f74445q = "downloadId invalid";
            } else {
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                FileDownloadTaskInfo fileDownloadTaskInfoP = com.tencent.mm.plugin.downloader.model.r0.i().p(this.f74440i);
                if (fileDownloadTaskInfoP.f91610q && (i17 = fileDownloadTaskInfoP.f91602f) != 1 && i17 != 3) {
                    this.f74446r = "download_wait_wifi";
                }
                int i19 = fileDownloadTaskInfoP.f91602f;
                if (i19 != -1) {
                    if (i19 == 1) {
                        this.f74446r = "downloading";
                    } else if (i19 == 2) {
                        this.f74446r = "download_pause";
                    } else if (i19 != 3) {
                        if (i19 != 4) {
                            this.f74446r = "default";
                        } else {
                            this.f74446r = "download_fail";
                        }
                    } else if (w6.k(fileDownloadTaskInfoP.f91603g)) {
                        this.f74446r = "download_succ";
                    } else {
                        this.f74446r = "default";
                    }
                    m2.j("MicroMsg.JsApiQueryDownloadTask", "doQueryDownloadTask, state = %s", this.f74446r);
                    String str = this.f74446r;
                    if (str == "downloading" || str == "download_pause") {
                        long j16 = fileDownloadTaskInfoP.f91607n;
                        if (j16 != 0) {
                            this.f74447s = (long) ((fileDownloadTaskInfoP.f91606m / j16) * 100.0f);
                        }
                    }
                    if (fileDownloadTaskInfoP.f91610q && !w4.y(a3.f181960a) && (i16 = fileDownloadTaskInfoP.f91602f) != 3 && i16 != 1) {
                        this.f74446r = "download_wait_wifi";
                    }
                    this.f74444p = false;
                } else {
                    this.f74445q = "fail_apilevel_too_low";
                }
            }
        } else {
            this.f74443o = new JSONArray();
            for (int i26 = 0; i26 < this.f74441m.length(); i26++) {
                long jOptLong = this.f74441m.optLong(i26);
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                FileDownloadTaskInfo fileDownloadTaskInfoP2 = com.tencent.mm.plugin.downloader.model.r0.i().p(jOptLong);
                JSONArray jSONArray4 = this.f74443o;
                JSONObject jSONObjectX2 = x(fileDownloadTaskInfoP2);
                try {
                    jSONObjectX2.put("downloadId", jOptLong);
                } catch (JSONException e17) {
                    m2.e("MicroMsg.JsApiQueryDownloadTask", e17.getMessage(), null);
                }
                jSONArray4.put(jSONObjectX2);
            }
            this.f74444p = false;
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74440i);
        parcel.writeInt(this.f74444p ? 1 : 0);
        parcel.writeString(this.f74445q);
        parcel.writeString(this.f74446r);
        parcel.writeLong(this.f74447s);
        JSONArray jSONArray = this.f74441m;
        parcel.writeString(jSONArray != null ? jSONArray.toString() : null);
        JSONArray jSONArray2 = this.f74442n;
        parcel.writeString(jSONArray2 != null ? jSONArray2.toString() : null);
        JSONArray jSONArray3 = this.f74443o;
        parcel.writeString(jSONArray3 != null ? jSONArray3.toString() : null);
    }

    public final JSONObject x(FileDownloadTaskInfo fileDownloadTaskInfo) throws JSONException {
        String str;
        int i16;
        JSONObject jSONObject = new JSONObject();
        int i17 = fileDownloadTaskInfo.f91602f;
        if (i17 == -1) {
            this.f74445q = "fail_apilevel_too_low";
            return jSONObject;
        }
        if (i17 == 1) {
            str = "downloading";
        } else if (i17 != 2) {
            str = "default";
            if (i17 != 3) {
                if (i17 == 4) {
                    str = "download_fail";
                }
            } else if (w6.k(fileDownloadTaskInfo.f91603g)) {
                str = "download_succ";
            }
        } else {
            str = "download_pause";
        }
        m2.j("MicroMsg.JsApiQueryDownloadTask", "doQueryDownloadTask, state = %s", str);
        if (fileDownloadTaskInfo.f91610q && !w4.y(a3.f181960a) && (i16 = fileDownloadTaskInfo.f91602f) != 3 && i16 != 1) {
            str = "download_wait_wifi";
        }
        long j16 = 0;
        if (str == "downloading" || str == "download_pause") {
            long j17 = fileDownloadTaskInfo.f91607n;
            if (j17 != 0) {
                j16 = (long) ((fileDownloadTaskInfo.f91606m / j17) * 100.0f);
            }
        }
        try {
            jSONObject.put("appId", fileDownloadTaskInfo.f91605i);
            jSONObject.put("downloadId", fileDownloadTaskInfo.f91600d);
            jSONObject.put("state", str);
            jSONObject.put("progress", j16);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiQueryDownloadTask", e16.getMessage(), null);
        }
        return jSONObject;
    }

    public JsApiQueryDownloadTask$QueryDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
