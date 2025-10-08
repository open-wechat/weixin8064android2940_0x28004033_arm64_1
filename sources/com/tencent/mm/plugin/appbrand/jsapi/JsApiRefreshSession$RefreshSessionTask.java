package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import java.util.HashMap;
import wq4.j17;
import wq4.ks3;
import wq4.ls3;

/* loaded from: classes8.dex */
public class JsApiRefreshSession$RefreshSessionTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiRefreshSession$RefreshSessionTask> CREATOR = new pb();

    /* renamed from: f, reason: collision with root package name */
    public j0 f74175f;

    /* renamed from: g, reason: collision with root package name */
    public l f74176g;

    /* renamed from: h, reason: collision with root package name */
    public int f74177h;

    /* renamed from: i, reason: collision with root package name */
    public String f74178i;

    /* renamed from: m, reason: collision with root package name */
    public int f74179m;

    /* renamed from: n, reason: collision with root package name */
    public int f74180n;

    /* renamed from: o, reason: collision with root package name */
    public int f74181o;

    /* renamed from: p, reason: collision with root package name */
    public int f74182p;

    /* renamed from: q, reason: collision with root package name */
    public int f74183q;

    /* renamed from: r, reason: collision with root package name */
    public String f74184r;

    public JsApiRefreshSession$RefreshSessionTask() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74179m = parcel.readInt();
        this.f74180n = parcel.readInt();
        this.f74181o = parcel.readInt();
        this.f74177h = parcel.readInt();
        this.f74178i = parcel.readString();
        this.f74182p = parcel.readInt();
        this.f74183q = parcel.readInt();
        this.f74184r = parcel.readString();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        String str;
        HashMap map = new HashMap();
        int i16 = this.f74181o;
        if (i16 != 1) {
            if (i16 != 2) {
                str = com.tencent.mm.sdk.platformtools.x8.K0(this.f74184r) ? "fail" : String.format("fail:%s", this.f74184r);
                map.put("errCode", "-1");
                this.f74176g.a(this.f74177h, this.f74175f.r(str, map));
            } else {
                str = com.tencent.mm.sdk.platformtools.x8.K0(this.f74184r) ? "fail" : String.format("fail:%s", this.f74184r);
                map.put("errCode", this.f74180n + "");
                this.f74176g.a(this.f74177h, this.f74175f.r(str, map));
            }
        } else {
            map.put("expireIn", this.f74179m + "");
            map.put("errCode", this.f74180n + "");
            this.f74176g.a(this.f74177h, this.f74175f.r("ok", map));
        }
        r();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ks3();
        lVar.f66575b = new ls3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/js-refreshsession";
        lVar.f66577d = aj.f.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ks3 ks3Var = new ks3();
        ks3Var.f403404d = this.f74178i;
        ks3Var.f403405e = this.f74182p;
        lVar.f66574a = ks3Var;
        if (this.f74183q > 0) {
            j17 j17Var = new j17();
            ks3Var.f403406f = j17Var;
            j17Var.f402036e = this.f74183q;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRefreshSession", "refreshSession appId %s, versionType, statScene %d", this.f74178i, Integer.valueOf(this.f74182p), Integer.valueOf(this.f74183q));
        com.tencent.mm.modelbase.c3.d(lVar.a(), new ob(this), true);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f74179m);
        parcel.writeInt(this.f74180n);
        parcel.writeInt(this.f74181o);
        parcel.writeInt(this.f74177h);
        parcel.writeString(this.f74178i);
        parcel.writeInt(this.f74182p);
        parcel.writeInt(this.f74183q);
        parcel.writeString(this.f74184r);
    }

    public JsApiRefreshSession$RefreshSessionTask(Parcel parcel) {
        q(parcel);
    }
}
