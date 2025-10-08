package com.tencent.mm.minigame.download.mmdownloader;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import eo.i;
import gx.v1;
import java.io.IOException;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes.dex */
class JsApiAddDownloadTaskForWVA$AddDownloadTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiAddDownloadTaskForWVA$AddDownloadTask> CREATOR = new a();

    /* renamed from: f, reason: collision with root package name */
    public final j0 f64996f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f64997g;

    /* renamed from: h, reason: collision with root package name */
    public final int f64998h;

    /* renamed from: i, reason: collision with root package name */
    public String f64999i;

    /* renamed from: m, reason: collision with root package name */
    public String f65000m;

    /* renamed from: n, reason: collision with root package name */
    public String f65001n;

    /* renamed from: o, reason: collision with root package name */
    public long f65002o;

    /* renamed from: p, reason: collision with root package name */
    public String f65003p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f65004q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f65005r;

    /* renamed from: s, reason: collision with root package name */
    public String f65006s;

    /* renamed from: t, reason: collision with root package name */
    public int f65007t;

    /* renamed from: u, reason: collision with root package name */
    public int f65008u;

    /* renamed from: v, reason: collision with root package name */
    public String f65009v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f65010w;

    /* renamed from: x, reason: collision with root package name */
    public String f65011x;

    /* renamed from: y, reason: collision with root package name */
    public long f65012y;

    public JsApiAddDownloadTaskForWVA$AddDownloadTask(j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) throws JSONException, IOException {
        this.f64996f = j0Var;
        this.f64997g = t8Var;
        this.f64998h = i16;
        this.f64999i = t8Var.getRuntime().Q();
        this.f65000m = jSONObject.optString("taskUrl");
        this.f65001n = jSONObject.optString("fileMd5");
        this.f65002o = jSONObject.optLong("taskSize", 0L);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("appId", t8Var.getAppId());
            this.f65003p = jSONObject2.toString();
            this.f65004q = jSONObject.optBoolean("downloadInWifi", false);
            this.f65005r = jSONObject.optBoolean("showNotification", true);
            this.f65006s = jSONObject.optString("notificationTitle", "");
            this.f65007t = 1;
            this.f65008u = 1378;
            try {
                String strOptString = jSONObject.optString("destPath");
                m2.j("MicroMsg.WVA.addDownloadTaskForWVA", "wva.addDownloadTask: [%s] taskUrl:%s, path:%s", this.f64999i, this.f65000m, strOptString);
                t1 fileSystem = t8Var.getFileSystem();
                Objects.requireNonNull(fileSystem);
                r6 r6VarResolvePath = fileSystem.resolvePath(strOptString);
                Objects.requireNonNull(r6VarResolvePath);
                this.f65009v = r6VarResolvePath.o();
                this.f65010w = true;
            } catch (NullPointerException e16) {
                m2.n("MicroMsg.WVA.addDownloadTaskForWVA", e16, "destPath resolve failed", new Object[0]);
                throw new IOException("destPath resolve failed");
            }
        } catch (JSONException e17) {
            throw new RuntimeException(e17);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f64999i = parcel.readString();
        this.f65000m = parcel.readString();
        this.f65001n = parcel.readString();
        this.f65002o = parcel.readLong();
        this.f65003p = parcel.readString();
        this.f65004q = parcel.readInt() == 1;
        this.f65005r = parcel.readInt() == 1;
        this.f65007t = parcel.readInt();
        this.f65010w = parcel.readInt() == 1;
        this.f65011x = parcel.readString();
        this.f65012y = parcel.readLong();
        this.f65008u = parcel.readInt();
        this.f65009v = parcel.readString();
        this.f65006s = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f65010w;
        j0 j0Var = this.f64996f;
        int i16 = this.f64998h;
        t8 t8Var = this.f64997g;
        if (z16) {
            t8Var.a(i16, j0Var.o(x8.K0(this.f65011x) ? "fail" : String.format("fail:%s", this.f65011x)));
            return;
        }
        HashMap map = new HashMap();
        map.put("downloadId", Long.valueOf(this.f65012y));
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        long jB;
        j1.i();
        if (j1.u().l()) {
            long j16 = this.f65002o;
            if (j16 > 0 && !i.c(j16)) {
                this.f65011x = "fail_sdcard_has_not_enough_space";
            } else if (x8.K0(this.f65000m)) {
                this.f65011x = "fail_invalid_url";
            } else {
                m2.j("MicroMsg.WVA.addDownloadTaskForWVA", "runInMainProcess taskUrl:%s mTaskSize:%d, md5:%s destPath:%s", this.f65000m, Long.valueOf(this.f65002o), this.f65001n, this.f65009v);
                t0 t0Var = new t0(null);
                t0Var.f91787a = this.f65000m;
                t0Var.f91789c = this.f65002o;
                t0Var.f91790d = this.f64999i;
                t0Var.f91791e = this.f65001n;
                t0Var.f91795i = false;
                t0Var.f91792f = 5;
                t0Var.f91798l = this.f65008u;
                t0Var.f91803q = this.f65003p;
                t0Var.f91801o = true;
                t0Var.f91812z = this.f65009v;
                t0Var.f91800n = this.f65004q;
                t0Var.f91796j = this.f65005r;
                t0Var.A = this.f65006s;
                t0Var.D = true;
                if (this.f65007t == 1) {
                    ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                    jB = r0.i().c(t0Var);
                } else {
                    ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                    jB = r0.i().b(t0Var);
                }
                m2.j("MicroMsg.WVA.addDownloadTaskForWVA", "doAddDownloadTaskStraight, downloadId = " + jB, null);
                if (jB <= 0) {
                    m2.e("MicroMsg.WVA.addDownloadTaskForWVA", "doAddDownloadTaskStraight fail, downloadId = " + jB, null);
                    this.f65011x = "";
                } else {
                    this.f65010w = false;
                    this.f65012y = jB;
                }
            }
        } else {
            this.f65011x = "fail_sdcard_not_ready";
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f64999i);
        parcel.writeString(this.f65000m);
        parcel.writeString(this.f65001n);
        parcel.writeLong(this.f65002o);
        parcel.writeString(this.f65003p);
        parcel.writeInt(this.f65004q ? 1 : 0);
        parcel.writeInt(this.f65005r ? 1 : 0);
        parcel.writeInt(this.f65007t);
        parcel.writeInt(this.f65010w ? 1 : 0);
        parcel.writeString(this.f65011x);
        parcel.writeLong(this.f65012y);
        parcel.writeInt(this.f65008u);
        parcel.writeString(this.f65009v);
        parcel.writeString(this.f65006s);
    }

    public JsApiAddDownloadTaskForWVA$AddDownloadTask(Parcel parcel) {
        q(parcel);
    }
}
