package com.tencent.mm.plugin.wepkg.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class WepkgPreloadFile implements Parcelable {
    public static final Parcelable.Creator<WepkgPreloadFile> CREATOR = new a0();

    /* renamed from: d, reason: collision with root package name */
    public String f178146d;

    /* renamed from: e, reason: collision with root package name */
    public String f178147e;

    /* renamed from: f, reason: collision with root package name */
    public String f178148f;

    /* renamed from: g, reason: collision with root package name */
    public String f178149g;

    /* renamed from: h, reason: collision with root package name */
    public String f178150h;

    /* renamed from: i, reason: collision with root package name */
    public String f178151i;

    /* renamed from: m, reason: collision with root package name */
    public String f178152m;

    /* renamed from: n, reason: collision with root package name */
    public String f178153n;

    /* renamed from: o, reason: collision with root package name */
    public int f178154o;

    /* renamed from: p, reason: collision with root package name */
    public int f178155p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f178156q;

    /* renamed from: r, reason: collision with root package name */
    public long f178157r;

    public WepkgPreloadFile(Parcel parcel) {
        this.f178146d = parcel.readString();
        this.f178147e = parcel.readString();
        this.f178148f = parcel.readString();
        this.f178149g = parcel.readString();
        this.f178150h = parcel.readString();
        this.f178151i = parcel.readString();
        this.f178152m = parcel.readString();
        this.f178153n = parcel.readString();
        this.f178154o = parcel.readInt();
        this.f178155p = parcel.readInt();
        this.f178156q = parcel.readByte() != 0;
        this.f178157r = parcel.readLong();
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.f178146d);
            jSONObject.put("pkgId", this.f178147e);
            jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.f178148f);
            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.f178149g);
            jSONObject.put("rid", this.f178150h);
            jSONObject.put("mimeType", this.f178151i);
            jSONObject.put("md5", this.f178152m);
            jSONObject.put("downloadUrl", this.f178153n);
            jSONObject.put("size", this.f178154o);
            jSONObject.put("downloadNetType", this.f178155p);
            jSONObject.put("completeDownload", this.f178156q);
            jSONObject.put("createTime", this.f178157r);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void b(dm4.c cVar) {
        if (cVar != null) {
            this.f178146d = cVar.field_key;
            this.f178147e = cVar.field_pkgId;
            this.f178148f = cVar.field_version;
            this.f178149g = cVar.field_filePath;
            this.f178150h = cVar.field_rid;
            this.f178151i = cVar.field_mimeType;
            this.f178152m = cVar.field_md5;
            this.f178153n = cVar.field_downloadUrl;
            this.f178154o = cVar.field_size;
            this.f178155p = cVar.field_downloadNetType;
            this.f178156q = cVar.field_completeDownload;
            this.f178157r = cVar.field_createTime;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178146d);
        parcel.writeString(this.f178147e);
        parcel.writeString(this.f178148f);
        parcel.writeString(this.f178149g);
        parcel.writeString(this.f178150h);
        parcel.writeString(this.f178151i);
        parcel.writeString(this.f178152m);
        parcel.writeString(this.f178153n);
        parcel.writeInt(this.f178154o);
        parcel.writeInt(this.f178155p);
        parcel.writeByte(this.f178156q ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f178157r);
    }
}
