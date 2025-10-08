package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class WebViewJSSDKFileItem implements Parcelable {

    /* renamed from: d */
    public String f172703d;

    /* renamed from: e */
    public String f172704e;

    /* renamed from: f */
    public String f172705f;

    /* renamed from: g */
    public String f172706g;

    /* renamed from: h */
    public String f172707h;

    /* renamed from: i */
    public String f172708i;

    /* renamed from: m */
    public String f172709m;

    /* renamed from: n */
    public int f172710n;

    /* renamed from: o */
    public int f172711o;

    /* renamed from: p */
    public int f172712p;

    /* renamed from: q */
    public int f172713q;

    /* renamed from: r */
    public f4 f172714r;

    /* renamed from: s */
    public boolean f172715s;

    /* renamed from: t */
    public boolean f172716t;

    /* renamed from: u */
    public boolean f172717u;

    /* renamed from: v */
    public Bundle f172718v;

    public WebViewJSSDKFileItem() {
        this.f172716t = true;
        this.f172717u = true;
        this.f172718v = new Bundle();
    }

    public JSONObject a() throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", this.f172703d);
            jSONObject.put(gl.d4.COL_LOCALID, this.f172704e);
            jSONObject.put("thumbFilePath", this.f172705f);
            jSONObject.put("origFilePath", this.f172706g);
            jSONObject.put("serverId", this.f172707h);
            jSONObject.put("mediaId", this.f172708i);
            jSONObject.put(DownloadInfo.FILENAME, this.f172709m);
            jSONObject.put("mediaType", this.f172710n);
            jSONObject.put("size", this.f172711o);
            jSONObject.put("width", this.f172712p);
            jSONObject.put("height", this.f172713q);
            f4 f4Var = this.f172714r;
            if (f4Var != null) {
                jSONObject.put("cdnInfo", f4Var.a());
            }
            jSONObject.put("upload", this.f172715s);
            jSONObject.put("needCompress", this.f172716t);
            jSONObject.put("needUploadCDNInfo", this.f172717u);
            Bundle bundle = this.f172718v;
            if (bundle == null) {
                string = "";
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    for (String str : bundle.keySet()) {
                        jSONObject2.put(str, bundle.get(str));
                    }
                } catch (JSONException unused) {
                }
                string = jSONObject2.toString();
            }
            jSONObject.put("extra", string);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public abstract String b();

    public abstract String c();

    public void d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        this.f172703d = jSONObject.optString("appId");
        this.f172704e = jSONObject.optString(gl.d4.COL_LOCALID);
        this.f172705f = jSONObject.optString("thumbFilePath");
        this.f172706g = jSONObject.optString("origFilePath");
        this.f172707h = jSONObject.optString("serverId");
        this.f172708i = jSONObject.optString("mediaId");
        this.f172709m = jSONObject.optString(DownloadInfo.FILENAME);
        this.f172710n = jSONObject.optInt("mediaType");
        this.f172711o = jSONObject.optInt("size");
        this.f172712p = jSONObject.optInt("width");
        this.f172713q = jSONObject.optInt("height");
        String strOptString = jSONObject.optString("cdnInfo");
        f4 f4Var = new f4();
        try {
            JSONObject jSONObject2 = new JSONObject(strOptString);
            f4Var.field_aesKey = jSONObject2.optString("aesKey");
            f4Var.field_fileId = jSONObject2.optString("fileId");
            f4Var.field_fileUrl = jSONObject2.optString("fileUrl");
            f4Var.field_fileLength = jSONObject2.optInt("fileLength");
        } catch (JSONException unused) {
        }
        this.f172714r = f4Var;
        this.f172715s = jSONObject.optBoolean("upload");
        this.f172716t = jSONObject.optBoolean("needCompress", true);
        this.f172717u = jSONObject.optBoolean("needUploadCDNInfo", true);
        String strOptString2 = jSONObject.optString("extra");
        Bundle bundle = new Bundle();
        if (strOptString2 != null && !strOptString2.isEmpty()) {
            try {
                JSONObject jSONObject3 = new JSONObject(strOptString2);
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject3.get(next);
                    if (obj instanceof String) {
                        bundle.putString(next, (String) obj);
                    } else if (obj instanceof Integer) {
                        bundle.putInt(next, ((Integer) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(next, ((Long) obj).longValue());
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(next, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(next, ((Byte) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(next, ((Character) obj).charValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(next, ((Float) obj).floatValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(next, ((Short) obj).shortValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(next, ((Double) obj).doubleValue());
                    } else {
                        bundle.putString(next, obj.toString());
                    }
                }
            } catch (JSONException unused2) {
            }
        }
        this.f172718v = bundle;
    }

    public void e(dm.g gVar) {
        if (this.f172714r == null) {
            this.f172714r = new f4();
        }
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItem", "sceneResult info is null", null);
            return;
        }
        f4 f4Var = this.f172714r;
        f4Var.field_aesKey = gVar.field_aesKey;
        f4Var.field_fileId = gVar.field_fileId;
        f4Var.field_fileUrl = gVar.field_fileUrl;
        f4Var.field_fileLength = (int) gVar.field_fileLength;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f172703d);
        parcel.writeString(this.f172704e);
        parcel.writeString(this.f172705f);
        parcel.writeString(this.f172706g);
        parcel.writeInt(this.f172710n);
        parcel.writeInt(this.f172711o);
        parcel.writeInt(this.f172712p);
        parcel.writeInt(this.f172713q);
        parcel.writeBundle(this.f172718v);
    }

    public WebViewJSSDKFileItem(Parcel parcel) {
        this.f172716t = true;
        this.f172717u = true;
        this.f172718v = new Bundle();
        this.f172703d = parcel.readString();
        this.f172704e = parcel.readString();
        this.f172705f = parcel.readString();
        this.f172706g = parcel.readString();
        this.f172710n = parcel.readInt();
        this.f172711o = parcel.readInt();
        this.f172712p = parcel.readInt();
        this.f172713q = parcel.readInt();
        this.f172718v = parcel.readBundle();
    }
}
