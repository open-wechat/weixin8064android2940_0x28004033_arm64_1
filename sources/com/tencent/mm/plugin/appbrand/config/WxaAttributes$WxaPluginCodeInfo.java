package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import h21.w4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class WxaAttributes$WxaPluginCodeInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaPluginCodeInfo> CREATOR = new w4();

    /* renamed from: d, reason: collision with root package name */
    public String f73012d;

    /* renamed from: e, reason: collision with root package name */
    public int f73013e;

    /* renamed from: f, reason: collision with root package name */
    public String f73014f;

    /* renamed from: g, reason: collision with root package name */
    public String f73015g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f73016h;

    /* renamed from: i, reason: collision with root package name */
    public final List f73017i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public long f73018m;

    /* renamed from: n, reason: collision with root package name */
    public String f73019n;

    /* renamed from: o, reason: collision with root package name */
    public String f73020o;

    public WxaAttributes$WxaPluginCodeInfo() {
    }

    public static List a(Object obj) throws JSONException {
        JSONArray jSONArray;
        if (obj == null) {
            return null;
        }
        try {
            if (obj instanceof String) {
                jSONArray = new JSONArray((String) obj);
            } else if (obj instanceof JSONArray) {
                jSONArray = (JSONArray) obj;
            } else {
                m2.e("MicroMsg.AppBrand.WxaAttributes.WxaPluginCodeInfo", "WxaPluginCodeInfo.optPluginCodeInfoList() invalid pluginCodeObj:%s", obj.getClass().getName());
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                LinkedList linkedList = new LinkedList();
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    if (jSONObject != null) {
                        WxaAttributes$WxaPluginCodeInfo wxaAttributes$WxaPluginCodeInfo = new WxaAttributes$WxaPluginCodeInfo();
                        List list = wxaAttributes$WxaPluginCodeInfo.f73017i;
                        wxaAttributes$WxaPluginCodeInfo.f73012d = jSONObject.optString("plugin_id");
                        wxaAttributes$WxaPluginCodeInfo.f73013e = jSONObject.optInt("inner_version");
                        wxaAttributes$WxaPluginCodeInfo.f73014f = jSONObject.optString("md5");
                        wxaAttributes$WxaPluginCodeInfo.f73015g = jSONObject.optString("prefix_path");
                        wxaAttributes$WxaPluginCodeInfo.f73016h = jSONObject.optBoolean("auto_update") || jSONObject.optInt("auto_update", 0) > 0;
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("contexts");
                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                            ((LinkedList) list).add(0);
                        } else {
                            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                                ((LinkedList) list).add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i17)));
                            }
                        }
                        wxaAttributes$WxaPluginCodeInfo.f73018m = jSONObject.optLong("dev_key");
                        wxaAttributes$WxaPluginCodeInfo.f73019n = jSONObject.optString("version_desc");
                        wxaAttributes$WxaPluginCodeInfo.f73020o = jSONObject.optString("semver");
                        linkedList.add(wxaAttributes$WxaPluginCodeInfo);
                    }
                }
                return linkedList;
            }
            return null;
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrand.WxaAttributes.WxaPluginCodeInfo", "parse json array, e = %s", e16);
            return null;
        }
    }

    public static List b(List list, Object obj, int i16) {
        List list2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo = (WxaAttributes$WxaWidgetInfo) it.next();
                if (wxaAttributes$WxaWidgetInfo.f73053d == i16) {
                    list2 = wxaAttributes$WxaWidgetInfo.f73055f;
                }
            }
        }
        return list2 == null ? a(obj) : list2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f73012d);
        parcel.writeInt(this.f73013e);
        parcel.writeString(this.f73014f);
        parcel.writeString(this.f73015g);
        parcel.writeByte(this.f73016h ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f73017i);
        parcel.writeLong(this.f73018m);
        parcel.writeString(this.f73019n);
        parcel.writeString(this.f73020o);
    }

    public WxaAttributes$WxaPluginCodeInfo(Parcel parcel) {
        this.f73012d = parcel.readString();
        this.f73013e = parcel.readInt();
        this.f73014f = parcel.readString();
        this.f73015g = parcel.readString();
        this.f73016h = parcel.readByte() == 1;
        parcel.readList(this.f73017i, Integer.class.getClassLoader());
        this.f73018m = parcel.readLong();
        this.f73019n = parcel.readString();
        this.f73020o = parcel.readString();
    }
}
