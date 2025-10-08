package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.a5;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class WxaAttributes$WxaWidgetInfo implements Parcelable {
    public static final Parcelable.Creator<WxaAttributes$WxaWidgetInfo> CREATOR = new a5();

    /* renamed from: d */
    public int f73053d;

    /* renamed from: e */
    public String f73054e;

    /* renamed from: f */
    public List f73055f;

    public WxaAttributes$WxaWidgetInfo(Parcel parcel) {
        this.f73053d = parcel.readInt();
        this.f73054e = parcel.readString();
        this.f73055f = parcel.createTypedArrayList(WxaAttributes$WxaPluginCodeInfo.CREATOR);
    }

    public static List a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            return b(new JSONArray(str));
        } catch (JSONException e16) {
            m2.e("MicroMsg.AppBrand.WxaAttributes.WxaPluginCodeInfo", "parse json array, e = %s", e16);
            return null;
        }
    }

    public static List b(JSONArray jSONArray) throws JSONException {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    LinkedList linkedList = new LinkedList();
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i16);
                        if (jSONObject != null) {
                            WxaAttributes$WxaWidgetInfo wxaAttributes$WxaWidgetInfo = new WxaAttributes$WxaWidgetInfo();
                            wxaAttributes$WxaWidgetInfo.f73053d = jSONObject.optInt("package_type");
                            wxaAttributes$WxaWidgetInfo.f73054e = jSONObject.optString("wxapkg_md5");
                            if (ym5.a.a(na5.a.f309578a, wxaAttributes$WxaWidgetInfo.f73053d)) {
                                wxaAttributes$WxaWidgetInfo.f73055f = WxaAttributes$WxaPluginCodeInfo.a(jSONObject.opt("separated_plugin_list"));
                                linkedList.add(wxaAttributes$WxaWidgetInfo);
                            }
                        }
                    }
                    return linkedList;
                }
            } catch (JSONException e16) {
                m2.e("MicroMsg.AppBrand.WxaAttributes.WxaPluginCodeInfo", "parse json array, e = %s", e16);
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f73053d);
        parcel.writeString(this.f73054e);
        parcel.writeTypedList(this.f73055f);
    }
}
