package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import rf4.m;
import rf4.s0;
import rf4.t0;
import rf4.u0;

/* loaded from: classes10.dex */
public class BindCardOrder implements Parcelable {
    public static final Parcelable.Creator<BindCardOrder> CREATOR = new m();

    /* renamed from: d, reason: collision with root package name */
    public String f169578d;

    /* renamed from: e, reason: collision with root package name */
    public String f169579e;

    /* renamed from: f, reason: collision with root package name */
    public String f169580f;

    /* renamed from: g, reason: collision with root package name */
    public int f169581g;

    /* renamed from: h, reason: collision with root package name */
    public String f169582h;

    /* renamed from: i, reason: collision with root package name */
    public String f169583i;

    /* renamed from: m, reason: collision with root package name */
    public String f169584m;

    /* renamed from: n, reason: collision with root package name */
    public String f169585n;

    /* renamed from: o, reason: collision with root package name */
    public int f169586o;

    /* renamed from: p, reason: collision with root package name */
    public int f169587p;

    /* renamed from: q, reason: collision with root package name */
    public u0 f169588q;

    /* renamed from: r, reason: collision with root package name */
    public s0 f169589r;

    /* renamed from: s, reason: collision with root package name */
    public t0 f169590s;

    public BindCardOrder() {
        this.f169578d = "";
        this.f169579e = "";
        this.f169580f = "";
        this.f169583i = "";
        this.f169584m = "";
        this.f169585n = "";
    }

    public void a(JSONObject jSONObject) {
        String string = jSONObject == null ? "" : jSONObject.toString();
        this.f169578d = string;
        m2.j("MicroMsg.BindCardOrder", "feed json %s", string);
        try {
            jSONObject.optInt("show_bind_succ_page", 0);
            this.f169579e = jSONObject.optString("bind_succ_btn_wording", "");
            this.f169580f = jSONObject.optString("bind_succ_remind_wording", "");
            this.f169581g = jSONObject.optInt("jump_type", 0);
            this.f169585n = jSONObject.optString("bind_serial");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("activity_info");
            u0 u0Var = new u0();
            this.f169588q = u0Var;
            if (jSONObjectOptJSONObject != null) {
                u0Var.a(jSONObjectOptJSONObject);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("h5_info");
            if (jSONObjectOptJSONObject2 != null) {
                s0 s0Var = new s0();
                this.f169589r = s0Var;
                s0Var.a(jSONObjectOptJSONObject2);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("native_info");
            if (jSONObjectOptJSONObject3 != null) {
                s0 s0Var2 = new s0();
                this.f169589r = s0Var2;
                s0Var2.a(jSONObjectOptJSONObject3);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("tinyapp_info");
            if (jSONObjectOptJSONObject4 != null) {
                t0 t0Var = new t0();
                this.f169590s = t0Var;
                t0Var.a(jSONObjectOptJSONObject4);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BindCardOrder", e16, "", new Object[0]);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f169578d);
    }

    public BindCardOrder(Parcel parcel) {
        this.f169578d = "";
        this.f169579e = "";
        this.f169580f = "";
        this.f169583i = "";
        this.f169584m = "";
        this.f169585n = "";
        this.f169578d = parcel.readString();
        try {
            a(new JSONObject(this.f169578d));
        } catch (Exception e16) {
            m2.n("MicroMsg.BindCardOrder", e16, "", new Object[0]);
        }
    }
}
