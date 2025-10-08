package com.tencent.mm.plugin.wepkg.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.ProviderConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class WepkgVersion implements Parcelable {
    public static final Parcelable.Creator<WepkgVersion> CREATOR = new v0();
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public String f178158d;

    /* renamed from: e, reason: collision with root package name */
    public String f178159e;

    /* renamed from: f, reason: collision with root package name */
    public String f178160f;

    /* renamed from: g, reason: collision with root package name */
    public String f178161g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f178162h;

    /* renamed from: i, reason: collision with root package name */
    public long f178163i;

    /* renamed from: m, reason: collision with root package name */
    public long f178164m;

    /* renamed from: n, reason: collision with root package name */
    public int f178165n;

    /* renamed from: o, reason: collision with root package name */
    public String f178166o;

    /* renamed from: p, reason: collision with root package name */
    public String f178167p;

    /* renamed from: q, reason: collision with root package name */
    public String f178168q;

    /* renamed from: r, reason: collision with root package name */
    public int f178169r;

    /* renamed from: s, reason: collision with root package name */
    public int f178170s;

    /* renamed from: t, reason: collision with root package name */
    public long f178171t;

    /* renamed from: u, reason: collision with root package name */
    public long f178172u;

    /* renamed from: v, reason: collision with root package name */
    public String f178173v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f178174w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f178175x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f178176y;

    /* renamed from: z, reason: collision with root package name */
    public int f178177z;

    public WepkgVersion(Parcel parcel) {
        this.f178158d = parcel.readString();
        this.f178159e = parcel.readString();
        this.f178160f = parcel.readString();
        this.f178161g = parcel.readString();
        this.f178162h = parcel.readByte() != 0;
        this.f178163i = parcel.readLong();
        this.f178164m = parcel.readLong();
        this.f178165n = parcel.readInt();
        this.f178166o = parcel.readString();
        this.f178167p = parcel.readString();
        this.f178168q = parcel.readString();
        this.f178169r = parcel.readInt();
        this.f178170s = parcel.readInt();
        this.f178171t = parcel.readLong();
        this.f178172u = parcel.readLong();
        this.f178173v = parcel.readString();
        this.f178174w = parcel.readByte() != 0;
        this.f178175x = parcel.readByte() != 0;
        this.f178176y = parcel.readByte() != 0;
        this.f178177z = parcel.readInt();
        this.A = parcel.readInt();
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", this.f178159e);
            jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.f178160f);
            jSONObject.put("pkgPath", this.f178161g);
            jSONObject.put("disableWvCache", this.f178162h);
            jSONObject.put("clearPkgTime", this.f178163i);
            jSONObject.put("checkIntervalTime", this.f178164m);
            jSONObject.put("packMethod", this.f178165n);
            jSONObject.put("domain", this.f178166o);
            jSONObject.put("md5", this.f178167p);
            jSONObject.put("downloadUrl", this.f178168q);
            jSONObject.put("pkgSize", this.f178169r);
            jSONObject.put("downloadNetType", this.f178170s);
            jSONObject.put("nextCheckTime", this.f178171t);
            jSONObject.put("charset", this.f178173v);
            jSONObject.put("bigPackageReady", this.f178174w);
            jSONObject.put("preloadFilesReady", this.f178175x);
            jSONObject.put("preloadFilesAtomic", this.f178176y);
            jSONObject.put("totalDownloadCount", this.f178177z);
            jSONObject.put("downloadTriggerType", this.A);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void b(dm4.e eVar) {
        if (eVar != null) {
            this.f178158d = eVar.field_pkgId;
            this.f178159e = eVar.field_appId;
            this.f178160f = eVar.field_version;
            this.f178161g = eVar.field_pkgPath;
            this.f178162h = eVar.field_disableWvCache;
            this.f178163i = eVar.field_clearPkgTime;
            this.f178164m = eVar.field_checkIntervalTime;
            this.f178165n = eVar.field_packMethod;
            this.f178166o = eVar.field_domain;
            this.f178167p = eVar.field_md5;
            this.f178168q = eVar.field_downloadUrl;
            this.f178169r = eVar.field_pkgSize;
            this.f178170s = eVar.field_downloadNetType;
            this.f178171t = eVar.field_nextCheckTime;
            this.f178172u = eVar.field_createTime;
            this.f178173v = eVar.field_charset;
            this.f178174w = eVar.field_bigPackageReady;
            this.f178175x = eVar.field_preloadFilesReady;
            this.f178176y = eVar.field_preloadFilesAtomic;
            this.f178177z = eVar.field_totalDownloadCount;
            this.A = eVar.field_downloadTriggerType;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178158d);
        parcel.writeString(this.f178159e);
        parcel.writeString(this.f178160f);
        parcel.writeString(this.f178161g);
        parcel.writeByte(this.f178162h ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f178163i);
        parcel.writeLong(this.f178164m);
        parcel.writeInt(this.f178165n);
        parcel.writeString(this.f178166o);
        parcel.writeString(this.f178167p);
        parcel.writeString(this.f178168q);
        parcel.writeInt(this.f178169r);
        parcel.writeInt(this.f178170s);
        parcel.writeLong(this.f178171t);
        parcel.writeLong(this.f178172u);
        parcel.writeString(this.f178173v);
        parcel.writeByte(this.f178174w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f178175x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f178176y ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f178177z);
        parcel.writeInt(this.A);
    }
}
