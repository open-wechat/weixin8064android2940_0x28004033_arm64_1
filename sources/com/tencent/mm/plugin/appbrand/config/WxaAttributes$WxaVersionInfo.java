package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import h21.y4;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class WxaAttributes$WxaVersionInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaVersionInfo> CREATOR = new y4();
    public WxaAttributes$HalfPage A;
    public long B;
    public String C;
    public boolean D;
    public long E;
    public List F;

    /* renamed from: d, reason: collision with root package name */
    public int f73023d;

    /* renamed from: e, reason: collision with root package name */
    public String f73024e;

    /* renamed from: f, reason: collision with root package name */
    public int f73025f;

    /* renamed from: g, reason: collision with root package name */
    public String f73026g;

    /* renamed from: h, reason: collision with root package name */
    public String f73027h;

    /* renamed from: i, reason: collision with root package name */
    public WxaAttributes$WxaVersionCoverImageInfo f73028i;

    /* renamed from: m, reason: collision with root package name */
    public List f73029m;

    /* renamed from: n, reason: collision with root package name */
    public int f73030n;

    /* renamed from: o, reason: collision with root package name */
    public List f73031o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f73032p;

    /* renamed from: q, reason: collision with root package name */
    public String f73033q;

    /* renamed from: r, reason: collision with root package name */
    public String f73034r;

    /* renamed from: s, reason: collision with root package name */
    public String f73035s;

    /* renamed from: t, reason: collision with root package name */
    public List f73036t;

    /* renamed from: u, reason: collision with root package name */
    public long f73037u;

    /* renamed from: v, reason: collision with root package name */
    public String f73038v;

    /* renamed from: w, reason: collision with root package name */
    public String f73039w;

    /* renamed from: x, reason: collision with root package name */
    public String f73040x;

    /* renamed from: y, reason: collision with root package name */
    public String f73041y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f73042z;

    public WxaAttributes$WxaVersionInfo() {
        this.f73038v = "";
        this.f73039w = "";
        this.f73040x = "";
        this.f73041y = "";
        this.f73042z = false;
        this.E = 0L;
    }

    public static WxaAttributes$WxaVersionInfo a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        SystemClock.elapsedRealtime();
        try {
            JSONObject jSONObject = new JSONObject(str);
            WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = new WxaAttributes$WxaVersionInfo();
            wxaAttributes$WxaVersionInfo.f73023d = jSONObject.optInt("AppVersion", 0);
            wxaAttributes$WxaVersionInfo.f73024e = jSONObject.optString("custom_version");
            wxaAttributes$WxaVersionInfo.f73025f = jSONObject.optInt("VersionState", -1);
            wxaAttributes$WxaVersionInfo.f73026g = jSONObject.optString("VersionMD5");
            wxaAttributes$WxaVersionInfo.f73027h = jSONObject.optString("device_orientation");
            wxaAttributes$WxaVersionInfo.f73034r = jSONObject.optString("client_js_ext_info");
            wxaAttributes$WxaVersionInfo.f73030n = jSONObject.optInt("code_size");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("loading_image_info");
            if (jSONObjectOptJSONObject != null) {
                WxaAttributes$WxaVersionCoverImageInfo wxaAttributes$WxaVersionCoverImageInfo = new WxaAttributes$WxaVersionCoverImageInfo();
                wxaAttributes$WxaVersionInfo.f73028i = wxaAttributes$WxaVersionCoverImageInfo;
                wxaAttributes$WxaVersionCoverImageInfo.f73021d = jSONObjectOptJSONObject.optString("url");
                wxaAttributes$WxaVersionInfo.f73028i.f73022e = jSONObjectOptJSONObject.optString("progressbar_color");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fake_native_loading_style_info");
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("white_style");
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("black_style");
                if (jSONObjectOptJSONObject3 != null) {
                    if (jSONObjectOptJSONObject3.has("navigation_bar_text_color")) {
                        wxaAttributes$WxaVersionInfo.f73038v = jSONObjectOptJSONObject3.optString("navigation_bar_text_color");
                    }
                    if (jSONObjectOptJSONObject3.has("background_color")) {
                        wxaAttributes$WxaVersionInfo.f73039w = jSONObjectOptJSONObject3.optString("background_color");
                    }
                }
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.has("navigation_bar_text_color")) {
                        wxaAttributes$WxaVersionInfo.f73040x = jSONObjectOptJSONObject4.optString("navigation_bar_text_color");
                    }
                    if (jSONObjectOptJSONObject4.has("background_color")) {
                        wxaAttributes$WxaVersionInfo.f73041y = jSONObjectOptJSONObject4.optString("background_color");
                    }
                }
            }
            wxaAttributes$WxaVersionInfo.f73031o = WxaAttributes$WxaVersionModuleInfo.b(jSONObject.optJSONArray("module_list"));
            wxaAttributes$WxaVersionInfo.f73032p = jSONObject.optBoolean("UseModule", false);
            wxaAttributes$WxaVersionInfo.f73033q = jSONObject.optString("EntranceModule");
            wxaAttributes$WxaVersionInfo.f73035s = jSONObject.optString("without_lib_md5");
            List listB = WxaAttributes$WxaWidgetInfo.b(jSONObject.optJSONArray("widget_list"));
            wxaAttributes$WxaVersionInfo.f73036t = listB;
            wxaAttributes$WxaVersionInfo.f73029m = WxaAttributes$WxaPluginCodeInfo.b(listB, jSONObject.opt("separated_plugin_list"), 22);
            wxaAttributes$WxaVersionInfo.f73037u = jSONObject.optLong("ForceSyncUpdateWhenLaunchLastInterval", -1L);
            wxaAttributes$WxaVersionInfo.f73042z = jSONObject.optBoolean("resizable", false);
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("halfPage");
            WxaAttributes$HalfPage wxaAttributes$HalfPage = new WxaAttributes$HalfPage();
            wxaAttributes$WxaVersionInfo.A = wxaAttributes$HalfPage;
            if (jSONObjectOptJSONObject5 != null) {
                wxaAttributes$HalfPage.f72981d = jSONObjectOptJSONObject5.optString("firstPageNavigationStyle");
            }
            wxaAttributes$WxaVersionInfo.B = jSONObject.optLong("template_id", -1L);
            wxaAttributes$WxaVersionInfo.C = jSONObject.optString("renderer");
            if (jSONObject.has("isTransparentBackgroundSupport")) {
                String strOptString = jSONObject.optString("isTransparentBackgroundSupport");
                if (strOptString == null) {
                    strOptString = "";
                }
                String strTrim = strOptString.trim();
                if (ym5.l.d("true", strTrim)) {
                    wxaAttributes$WxaVersionInfo.D = true;
                } else if (ym5.l.d("false", strTrim)) {
                    wxaAttributes$WxaVersionInfo.D = false;
                } else {
                    wxaAttributes$WxaVersionInfo.D = "1".equals(strTrim);
                }
            }
            wxaAttributes$WxaVersionInfo.E = jSONObject.optLong("depend_lib_bit_flag", 0L);
            wxaAttributes$WxaVersionInfo.F = WxaAttributes$WxaChatToolInfo.a(jSONObject.optJSONArray("chat_tools"));
            return wxaAttributes$WxaVersionInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f73023d);
        parcel.writeString(this.f73024e);
        parcel.writeInt(this.f73025f);
        parcel.writeString(this.f73026g);
        parcel.writeString(this.f73027h);
        parcel.writeParcelable(this.f73028i, i16);
        parcel.writeTypedList(this.f73029m);
        parcel.writeInt(this.f73030n);
        parcel.writeTypedList(this.f73031o);
        parcel.writeByte(this.f73032p ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f73033q);
        parcel.writeString(this.f73034r);
        parcel.writeString(this.f73035s);
        parcel.writeTypedList(this.f73036t);
        parcel.writeString(this.f73038v);
        parcel.writeString(this.f73039w);
        parcel.writeString(this.f73040x);
        parcel.writeString(this.f73041y);
        parcel.writeByte(this.f73042z ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.B);
        parcel.writeParcelable(this.A, i16);
        parcel.writeString(this.C);
        parcel.writeByte(this.D ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.F);
    }

    public WxaAttributes$WxaVersionInfo(Parcel parcel) {
        this.f73038v = "";
        this.f73039w = "";
        this.f73040x = "";
        this.f73041y = "";
        this.f73042z = false;
        this.E = 0L;
        this.f73023d = parcel.readInt();
        this.f73024e = parcel.readString();
        this.f73025f = parcel.readInt();
        this.f73026g = parcel.readString();
        this.f73027h = parcel.readString();
        this.f73028i = (WxaAttributes$WxaVersionCoverImageInfo) parcel.readParcelable(WxaAttributes$WxaVersionCoverImageInfo.class.getClassLoader());
        this.f73029m = parcel.createTypedArrayList(WxaAttributes$WxaPluginCodeInfo.CREATOR);
        this.f73030n = parcel.readInt();
        this.f73031o = parcel.createTypedArrayList(WxaAttributes$WxaVersionModuleInfo.CREATOR);
        this.f73032p = parcel.readByte() != 0;
        this.f73033q = parcel.readString();
        this.f73034r = parcel.readString();
        this.f73035s = parcel.readString();
        this.f73036t = parcel.createTypedArrayList(WxaAttributes$WxaWidgetInfo.CREATOR);
        this.f73038v = parcel.readString();
        this.f73039w = parcel.readString();
        this.f73040x = parcel.readString();
        this.f73041y = parcel.readString();
        this.f73042z = parcel.readByte() > 0;
        this.B = parcel.readLong();
        this.A = (WxaAttributes$HalfPage) parcel.readParcelable(WxaAttributes$HalfPage.class.getClassLoader());
        this.C = parcel.readString();
        this.D = parcel.readByte() > 0;
        this.F = parcel.createTypedArrayList(WxaAttributes$WxaChatToolInfo.CREATOR);
    }
}
