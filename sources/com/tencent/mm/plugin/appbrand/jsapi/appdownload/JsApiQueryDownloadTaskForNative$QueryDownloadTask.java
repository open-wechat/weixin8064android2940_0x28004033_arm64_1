package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gx.v1;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsApiQueryDownloadTaskForNative$QueryDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiQueryDownloadTaskForNative$QueryDownloadTask> CREATOR = new m1();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74448f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74449g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74450h;

    /* renamed from: i, reason: collision with root package name */
    public long f74451i;

    /* renamed from: m, reason: collision with root package name */
    public JSONArray f74452m;

    /* renamed from: n, reason: collision with root package name */
    public JSONArray f74453n;

    /* renamed from: o, reason: collision with root package name */
    public JSONArray f74454o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f74455p;

    /* renamed from: q, reason: collision with root package name */
    public String f74456q;

    /* renamed from: r, reason: collision with root package name */
    public String f74457r;

    /* renamed from: s, reason: collision with root package name */
    public long f74458s;

    /* renamed from: t, reason: collision with root package name */
    public float f74459t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f74460u;

    public JsApiQueryDownloadTaskForNative$QueryDownloadTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74448f = j0Var;
        this.f74449g = t8Var;
        this.f74450h = i16;
        this.f74451i = jSONObject.optLong("downloadId");
        this.f74452m = jSONObject.optJSONArray("downloadIdArray");
        this.f74453n = jSONObject.optJSONArray("appIdArray");
        this.f74455p = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74451i = parcel.readLong();
        this.f74455p = parcel.readInt() == 1;
        this.f74456q = parcel.readString();
        this.f74457r = parcel.readString();
        this.f74458s = parcel.readLong();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        if (string != null) {
            try {
                this.f74452m = new JSONArray(string);
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiQueryDownloadTaskForNative", e16, "", new Object[0]);
            }
        }
        if (string2 != null) {
            this.f74453n = new JSONArray(string2);
        }
        if (string3 != null) {
            this.f74454o = new JSONArray(string3);
        }
        this.f74460u = parcel.readInt() == 1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f74455p;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74448f;
        int i16 = this.f74450h;
        t8 t8Var = this.f74449g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f74456q) ? "fail" : String.format("fail:%s", this.f74456q)));
            return;
        }
        HashMap map = new HashMap();
        JSONArray jSONArray = this.f74454o;
        if (jSONArray != null) {
            map.put("result", jSONArray);
        } else {
            map.put("downloadId", Long.valueOf(this.f74451i));
            map.put("state", this.f74457r);
            map.put("progress", Long.valueOf(this.f74458s));
            map.put("progress_float", Float.valueOf(this.f74459t));
            map.put("reserve_for_wifi", Boolean.valueOf(this.f74460u));
        }
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws JSONException {
        m2.j("MicroMsg.JsApiQueryDownloadTaskForNative", "doQueryDownloadTask, downloadId = %d", Long.valueOf(this.f74451i));
        JSONArray jSONArray = this.f74452m;
        if (jSONArray == null || jSONArray.length() <= 0) {
            JSONArray jSONArray2 = this.f74453n;
            if (jSONArray2 != null && jSONArray2.length() > 0) {
                this.f74454o = new JSONArray();
                for (int i16 = 0; i16 < this.f74453n.length(); i16++) {
                    String strOptString = this.f74453n.optString(i16);
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(strOptString);
                    JSONArray jSONArray3 = this.f74454o;
                    JSONObject jSONObjectX = x(fileDownloadTaskInfoQ);
                    try {
                        jSONObjectX.put("appId", strOptString);
                    } catch (JSONException e16) {
                        m2.e("MicroMsg.JsApiQueryDownloadTaskForNative", e16.getMessage(), null);
                    }
                    jSONArray3.put(jSONObjectX);
                }
                this.f74455p = false;
            } else if (this.f74451i <= 0) {
                this.f74456q = "downloadId invalid";
            } else {
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                FileDownloadTaskInfo fileDownloadTaskInfoP = com.tencent.mm.plugin.downloader.model.r0.i().p(this.f74451i);
                int i17 = fileDownloadTaskInfoP.f91602f;
                if (i17 != -1) {
                    if (i17 == 1) {
                        this.f74457r = "downloading";
                    } else if (i17 == 2) {
                        this.f74457r = "download_pause";
                    } else if (i17 != 3) {
                        if (i17 != 4) {
                            this.f74457r = "default";
                        } else {
                            this.f74457r = "download_fail";
                        }
                    } else if (w6.k(fileDownloadTaskInfoP.f91603g)) {
                        this.f74457r = "download_succ";
                    } else {
                        this.f74457r = "default";
                    }
                    m2.j("MicroMsg.JsApiQueryDownloadTaskForNative", "doQueryDownloadTask, state = %s", this.f74457r);
                    long j16 = fileDownloadTaskInfoP.f91607n;
                    if (j16 != 0) {
                        float f16 = fileDownloadTaskInfoP.f91606m;
                        float f17 = j16;
                        this.f74458s = (long) ((f16 / f17) * 100.0f);
                        this.f74459t = (f16 * 100.0f) / f17;
                    }
                    this.f74460u = fileDownloadTaskInfoP.f91611r;
                    this.f74455p = false;
                } else {
                    this.f74456q = "fail_apilevel_too_low";
                }
            }
        } else {
            this.f74454o = new JSONArray();
            for (int i18 = 0; i18 < this.f74452m.length(); i18++) {
                long jOptLong = this.f74452m.optLong(i18);
                ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                FileDownloadTaskInfo fileDownloadTaskInfoP2 = com.tencent.mm.plugin.downloader.model.r0.i().p(jOptLong);
                JSONArray jSONArray4 = this.f74454o;
                JSONObject jSONObjectX2 = x(fileDownloadTaskInfoP2);
                try {
                    jSONObjectX2.put("downloadId", jOptLong);
                } catch (JSONException e17) {
                    m2.e("MicroMsg.JsApiQueryDownloadTaskForNative", e17.getMessage(), null);
                }
                jSONArray4.put(jSONObjectX2);
            }
            this.f74455p = false;
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f74451i);
        parcel.writeInt(this.f74455p ? 1 : 0);
        parcel.writeString(this.f74456q);
        parcel.writeString(this.f74457r);
        parcel.writeLong(this.f74458s);
        JSONArray jSONArray = this.f74452m;
        parcel.writeString(jSONArray != null ? jSONArray.toString() : null);
        JSONArray jSONArray2 = this.f74453n;
        parcel.writeString(jSONArray2 != null ? jSONArray2.toString() : null);
        JSONArray jSONArray3 = this.f74454o;
        parcel.writeString(jSONArray3 != null ? jSONArray3.toString() : null);
        parcel.writeInt(this.f74460u ? 1 : 0);
    }

    public final JSONObject x(FileDownloadTaskInfo fileDownloadTaskInfo) throws JSONException {
        String str;
        float f16;
        JSONObject jSONObject = new JSONObject();
        int i16 = fileDownloadTaskInfo.f91602f;
        if (i16 == -1) {
            this.f74456q = "fail_apilevel_too_low";
            return jSONObject;
        }
        int i17 = 1;
        if (i16 == 1) {
            str = "downloading";
        } else if (i16 != 2) {
            str = "default";
            if (i16 != 3) {
                if (i16 == 4) {
                    str = "download_fail";
                }
            } else if (w6.k(fileDownloadTaskInfo.f91603g)) {
                str = "download_succ";
            }
        } else {
            str = "download_pause";
        }
        m2.j("MicroMsg.JsApiQueryDownloadTaskForNative", "doQueryDownloadTask, state = %s", str);
        long j16 = fileDownloadTaskInfo.f91607n;
        long j17 = 0;
        if (j16 != 0) {
            long j18 = fileDownloadTaskInfo.f91606m;
            f16 = (j18 * 100.0f) / j16;
            j17 = (100 * j18) / j16;
        } else {
            f16 = 0.0f;
        }
        try {
            jSONObject.put("appId", fileDownloadTaskInfo.f91605i);
            jSONObject.put("downloadId", fileDownloadTaskInfo.f91600d);
            jSONObject.put("state", str);
            jSONObject.put("progress", j17);
            jSONObject.put("progress_float", f16);
            if (!fileDownloadTaskInfo.f91611r) {
                i17 = 0;
            }
            jSONObject.put("reserve_for_wifi", i17);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiQueryDownloadTaskForNative", e16.getMessage(), null);
        }
        return jSONObject;
    }

    public JsApiQueryDownloadTaskForNative$QueryDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
