package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rf4.u;
import rg0.j1;

/* loaded from: classes10.dex */
public class ECardInfo implements Parcelable {
    public static final Parcelable.Creator<ECardInfo> CREATOR = new u();

    /* renamed from: d, reason: collision with root package name */
    public int f169597d;

    /* renamed from: e, reason: collision with root package name */
    public String f169598e;

    /* renamed from: f, reason: collision with root package name */
    public int f169599f;

    /* renamed from: g, reason: collision with root package name */
    public int f169600g;

    /* renamed from: h, reason: collision with root package name */
    public String f169601h;

    /* renamed from: i, reason: collision with root package name */
    public String f169602i;

    /* renamed from: m, reason: collision with root package name */
    public String f169603m;

    /* renamed from: n, reason: collision with root package name */
    public int f169604n;

    /* renamed from: o, reason: collision with root package name */
    public String f169605o;

    /* renamed from: p, reason: collision with root package name */
    public String f169606p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f169607q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public String f169608r;

    /* renamed from: s, reason: collision with root package name */
    public String f169609s;

    /* renamed from: t, reason: collision with root package name */
    public String f169610t;

    /* renamed from: u, reason: collision with root package name */
    public String f169611u;

    /* renamed from: v, reason: collision with root package name */
    public String f169612v;

    /* renamed from: w, reason: collision with root package name */
    public String f169613w;

    public ECardInfo() {
    }

    public static ECardInfo a() {
        String str = (String) j1.u().d().m(y2.USERINFO_WALLET_REALNAME_INFO_JSON_STRING_SYNC, null);
        if (!x8.K0(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("upload_reasons");
                ArrayList arrayList = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i16));
                    }
                }
                if (!jSONObject.has("ecard_info")) {
                    return null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ecard_info");
                ECardInfo eCardInfo = new ECardInfo();
                eCardInfo.f169612v = jSONObject.optString("guide_flag");
                eCardInfo.f169606p = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                eCardInfo.f169613w = jSONObject.optString("subtitle");
                eCardInfo.f169607q = new ArrayList(arrayList);
                eCardInfo.f169609s = jSONObject.optString("protocol_url");
                eCardInfo.f169610t = jSONObject.optString("left_protocol_wording");
                eCardInfo.f169611u = jSONObject.optString("right_protocol_wording");
                eCardInfo.f169608r = jSONObject.optString("done_button_wording");
                eCardInfo.f169597d = jSONObjectOptJSONObject.optInt("ecard_open_scene", 0);
                eCardInfo.f169598e = jSONObjectOptJSONObject.optString("ecard_type", "");
                eCardInfo.f169599f = jSONObjectOptJSONObject.optInt("show_check_box", 0);
                eCardInfo.f169600g = jSONObjectOptJSONObject.optInt("check_box_selected", 0);
                eCardInfo.f169601h = jSONObjectOptJSONObject.optString("check_box_left_wording", "");
                eCardInfo.f169602i = jSONObjectOptJSONObject.optString("check_box_right_wording", "");
                eCardInfo.f169603m = jSONObjectOptJSONObject.optString("check_box_url", "");
                eCardInfo.f169604n = jSONObjectOptJSONObject.optInt("is_upload_credid", 0);
                eCardInfo.f169605o = jSONObjectOptJSONObject.optString("upload_credit_url", "");
                return eCardInfo;
            } catch (JSONException e16) {
                m2.n("MicroMsg.ECardInfo", e16, "", new Object[0]);
            }
        }
        return null;
    }

    public static void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            j1.u().d().x(y2.USERINFO_WALLET_REALNAME_INFO_JSON_STRING_SYNC, jSONObject.toString());
        } else {
            j1.u().d().x(y2.USERINFO_WALLET_REALNAME_INFO_JSON_STRING_SYNC, "");
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f169597d);
        parcel.writeString(this.f169598e);
        parcel.writeInt(this.f169599f);
        parcel.writeInt(this.f169600g);
        parcel.writeString(this.f169601h);
        parcel.writeString(this.f169602i);
        parcel.writeString(this.f169603m);
        parcel.writeInt(this.f169604n);
        parcel.writeString(this.f169606p);
        parcel.writeStringList(this.f169607q);
        parcel.writeString(this.f169608r);
        parcel.writeString(this.f169609s);
        parcel.writeString(this.f169610t);
        parcel.writeString(this.f169611u);
        parcel.writeString(this.f169612v);
        parcel.writeString(this.f169613w);
    }

    public ECardInfo(Parcel parcel) {
        this.f169597d = parcel.readInt();
        this.f169598e = parcel.readString();
        this.f169599f = parcel.readInt();
        this.f169600g = parcel.readInt();
        this.f169601h = parcel.readString();
        this.f169602i = parcel.readString();
        this.f169603m = parcel.readString();
        this.f169604n = parcel.readInt();
        this.f169606p = parcel.readString();
        parcel.readStringList(this.f169607q);
        this.f169608r = parcel.readString();
        this.f169609s = parcel.readString();
        this.f169610t = parcel.readString();
        this.f169611u = parcel.readString();
        this.f169612v = parcel.readString();
        this.f169613w = parcel.readString();
    }
}
