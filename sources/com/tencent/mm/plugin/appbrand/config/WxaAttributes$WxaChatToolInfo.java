package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Constants;
import com.tencent.mm.sdk.platformtools.m2;
import h21.s4;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class WxaAttributes$WxaChatToolInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaChatToolInfo> CREATOR = new s4();

    /* renamed from: d, reason: collision with root package name */
    public String f72982d;

    /* renamed from: e, reason: collision with root package name */
    public String f72983e;

    /* renamed from: f, reason: collision with root package name */
    public String f72984f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f72985g;

    /* renamed from: h, reason: collision with root package name */
    public String[] f72986h;

    public WxaAttributes$WxaChatToolInfo(Parcel parcel) {
        this.f72982d = parcel.readString();
        this.f72983e = parcel.readString();
        this.f72984f = parcel.readString();
        this.f72985g = parcel.createStringArray();
        this.f72986h = parcel.createStringArray();
    }

    public static List a(JSONArray jSONArray) throws JSONException {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        if (jSONObject != null) {
                            WxaAttributes$WxaChatToolInfo wxaAttributes$WxaChatToolInfo = new WxaAttributes$WxaChatToolInfo();
                            wxaAttributes$WxaChatToolInfo.f72982d = jSONObject.optString("root");
                            wxaAttributes$WxaChatToolInfo.f72983e = jSONObject.optString("entry_page_path");
                            wxaAttributes$WxaChatToolInfo.f72984f = jSONObject.optString("desc");
                            wxaAttributes$WxaChatToolInfo.f72985g = b(jSONObject.optJSONArray(Constants.KEY_SCOPES));
                            wxaAttributes$WxaChatToolInfo.f72986h = b(jSONObject.optJSONArray("supported_materials"));
                            linkedList.add(wxaAttributes$WxaChatToolInfo);
                        }
                    }
                    return linkedList;
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.AppBrand.WxaAttributes", "parse json array, e = %s", e16);
            }
        }
        return null;
    }

    public static String[] b(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return new String[0];
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            strArr[i16] = jSONArray.optString(i16);
        }
        return strArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72982d);
        parcel.writeString(this.f72983e);
        parcel.writeString(this.f72984f);
        parcel.writeStringArray(this.f72985g);
        parcel.writeStringArray(this.f72986h);
    }
}
