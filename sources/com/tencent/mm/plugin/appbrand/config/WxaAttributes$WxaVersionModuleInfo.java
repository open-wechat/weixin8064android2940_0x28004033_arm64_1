package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h21.z4;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class WxaAttributes$WxaVersionModuleInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaVersionModuleInfo> CREATOR = new z4();

    /* renamed from: d, reason: collision with root package name */
    public String f73043d;

    /* renamed from: e, reason: collision with root package name */
    public String f73044e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f73045f;

    /* renamed from: g, reason: collision with root package name */
    public int f73046g;

    /* renamed from: h, reason: collision with root package name */
    public String[] f73047h;

    /* renamed from: i, reason: collision with root package name */
    public List f73048i;

    /* renamed from: m, reason: collision with root package name */
    public String f73049m;

    /* renamed from: n, reason: collision with root package name */
    public List f73050n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f73051o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f73052p;

    public WxaAttributes$WxaVersionModuleInfo(Parcel parcel) {
        this.f73043d = parcel.readString();
        this.f73044e = parcel.readString();
        this.f73045f = parcel.readByte() != 0;
        this.f73046g = parcel.readInt();
        this.f73047h = parcel.createStringArray();
        this.f73048i = parcel.createTypedArrayList(WxaAttributes$WxaPluginCodeInfo.CREATOR);
        this.f73049m = parcel.readString();
        this.f73050n = parcel.createTypedArrayList(WxaAttributes$WxaWidgetInfo.CREATOR);
        this.f73051o = parcel.readByte() != 0;
        this.f73052p = parcel.readByte() != 0;
    }

    public static List a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            return b(jSONArray);
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrand.WxaAttributes.WxaVersionModuleInfo", "parse json array, json = %s, e = %s", str, e16);
            return null;
        }
    }

    public static List b(JSONArray jSONArray) throws JSONException {
        String[] strArr;
        if (jSONArray == null) {
            return null;
        }
        try {
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                if (jSONObject != null) {
                    WxaAttributes$WxaVersionModuleInfo wxaAttributes$WxaVersionModuleInfo = new WxaAttributes$WxaVersionModuleInfo();
                    wxaAttributes$WxaVersionModuleInfo.f73043d = jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    if (jSONObject.has("md5")) {
                        wxaAttributes$WxaVersionModuleInfo.f73044e = jSONObject.getString("md5");
                    } else if (jSONObject.has("checkSumMd5")) {
                        wxaAttributes$WxaVersionModuleInfo.f73044e = jSONObject.getString("checkSumMd5");
                    }
                    wxaAttributes$WxaVersionModuleInfo.f73046g = jSONObject.optInt("size", 0);
                    wxaAttributes$WxaVersionModuleInfo.f73045f = jSONObject.optBoolean("independent", false);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("alias");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                        strArr = new String[0];
                    } else {
                        strArr = new String[jSONArrayOptJSONArray.length()];
                        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                            strArr[i17] = jSONArrayOptJSONArray.optString(i17);
                        }
                    }
                    wxaAttributes$WxaVersionModuleInfo.f73047h = strArr;
                    wxaAttributes$WxaVersionModuleInfo.f73049m = jSONObject.optString("without_lib_md5");
                    List listB = WxaAttributes$WxaWidgetInfo.b(jSONObject.optJSONArray("widget_list"));
                    wxaAttributes$WxaVersionModuleInfo.f73050n = listB;
                    wxaAttributes$WxaVersionModuleInfo.f73048i = WxaAttributes$WxaPluginCodeInfo.b(listB, jSONObject.opt("separated_plugin_list"), 23);
                    wxaAttributes$WxaVersionModuleInfo.f73051o = jSONObject.optBoolean("brotli", false);
                    wxaAttributes$WxaVersionModuleInfo.f73052p = jSONObject.optBoolean("parallelDownloadOnLaunchStage", false);
                    linkedList.add(wxaAttributes$WxaVersionModuleInfo);
                }
            }
            return linkedList;
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrand.WxaAttributes.WxaVersionModuleInfo", "parse json array, e = %s", e16);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73043d);
        parcel.writeString(this.f73044e);
        parcel.writeByte(this.f73045f ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f73046g);
        parcel.writeStringArray(this.f73047h);
        parcel.writeTypedList(this.f73048i);
        parcel.writeString(this.f73049m);
        parcel.writeTypedList(this.f73050n);
        parcel.writeByte(this.f73051o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f73052p ? (byte) 1 : (byte) 0);
    }
}
