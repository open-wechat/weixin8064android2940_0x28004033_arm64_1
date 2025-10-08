package com.tencent.mm.modelgeo;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ru0.a;

/* loaded from: classes10.dex */
public class Addr implements Parcelable {
    public static final Parcelable.Creator<Addr> CREATOR = new a();
    public String A;

    /* renamed from: d, reason: collision with root package name */
    public String f66773d;

    /* renamed from: e, reason: collision with root package name */
    public String f66774e;

    /* renamed from: f, reason: collision with root package name */
    public String f66775f;

    /* renamed from: g, reason: collision with root package name */
    public String f66776g;

    /* renamed from: h, reason: collision with root package name */
    public String f66777h;

    /* renamed from: i, reason: collision with root package name */
    public String f66778i;

    /* renamed from: m, reason: collision with root package name */
    public String f66779m;

    /* renamed from: n, reason: collision with root package name */
    public String f66780n;

    /* renamed from: o, reason: collision with root package name */
    public String f66781o;

    /* renamed from: p, reason: collision with root package name */
    public String f66782p;

    /* renamed from: q, reason: collision with root package name */
    public String f66783q;

    /* renamed from: r, reason: collision with root package name */
    public String f66784r;

    /* renamed from: s, reason: collision with root package name */
    public String f66785s;

    /* renamed from: t, reason: collision with root package name */
    public float f66786t;

    /* renamed from: u, reason: collision with root package name */
    public float f66787u;

    /* renamed from: v, reason: collision with root package name */
    public String f66788v;

    /* renamed from: w, reason: collision with root package name */
    public Object f66789w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f66790x;

    /* renamed from: y, reason: collision with root package name */
    public String f66791y;

    /* renamed from: z, reason: collision with root package name */
    public String f66792z;

    public String a() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f66774e;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        String str2 = this.f66775f;
        sb6.append(str2 != null ? str2 : "");
        sb6.append(b());
        return sb6.toString();
    }

    public String b() {
        StringBuilder sb6 = new StringBuilder();
        if (!x8.K0(this.f66776g)) {
            sb6.append(this.f66776g);
        } else if (x8.K0(this.f66777h)) {
            m2.e("MicroMsg.Addr", "locality & locality_shi all invalid!!!", null);
        } else {
            sb6.append(this.f66777h);
        }
        String str = this.f66778i;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        String str2 = this.f66779m;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        String str3 = this.f66780n;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        String str4 = this.f66781o;
        sb6.append(str4 != null ? str4 : "");
        return sb6.toString();
    }

    public String c() {
        if (!x8.K0(this.f66784r)) {
            return this.f66784r;
        }
        if (!x8.K0(this.f66773d)) {
            return this.f66773d;
        }
        if (!x8.K0(this.f66783q)) {
            return this.f66783q;
        }
        m2.e("MicroMsg.Addr", "all invalid!!!", null);
        return "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("address='" + this.f66773d + '\'');
        sb6.append(", country='" + this.f66774e + '\'');
        sb6.append(", administrative_area_level_1='" + this.f66775f + '\'');
        sb6.append(", locality='" + this.f66776g + '\'');
        sb6.append(", locality_shi='" + this.f66777h + '\'');
        sb6.append(", sublocality='" + this.f66778i + '\'');
        sb6.append(", neighborhood='" + this.f66779m + '\'');
        sb6.append(", route='" + this.f66780n + '\'');
        sb6.append(", streetNum='" + this.f66781o + '\'');
        sb6.append(", town='" + this.f66782p + '\'');
        sb6.append(", roughAddr='" + this.f66783q + '\'');
        sb6.append(", poi_name='" + this.f66784r + '\'');
        StringBuilder sb7 = new StringBuilder(", lat=");
        sb7.append(this.f66786t);
        sb6.append(sb7.toString());
        sb6.append(", lng=" + this.f66787u);
        sb6.append(", tag=" + this.f66789w);
        sb6.append(", cityCode=" + this.f66791y);
        sb6.append(", nationalCode=" + this.f66788v);
        sb6.append(", addressNameId=" + this.f66790x);
        sb6.append(", adCode=" + this.f66792z);
        sb6.append(", countryCode=" + this.A);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        String str = this.f66773d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.f66774e;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = this.f66775f;
        if (str3 == null) {
            str3 = "";
        }
        parcel.writeString(str3);
        String str4 = this.f66776g;
        if (str4 == null) {
            str4 = "";
        }
        parcel.writeString(str4);
        String str5 = this.f66777h;
        if (str5 == null) {
            str5 = "";
        }
        parcel.writeString(str5);
        String str6 = this.f66778i;
        if (str6 == null) {
            str6 = "";
        }
        parcel.writeString(str6);
        String str7 = this.f66779m;
        if (str7 == null) {
            str7 = "";
        }
        parcel.writeString(str7);
        String str8 = this.f66780n;
        if (str8 == null) {
            str8 = "";
        }
        parcel.writeString(str8);
        String str9 = this.f66781o;
        if (str9 == null) {
            str9 = "";
        }
        parcel.writeString(str9);
        String str10 = this.f66782p;
        if (str10 == null) {
            str10 = "";
        }
        parcel.writeString(str10);
        String str11 = this.f66783q;
        if (str11 == null) {
            str11 = "";
        }
        parcel.writeString(str11);
        String str12 = this.f66784r;
        if (str12 == null) {
            str12 = "";
        }
        parcel.writeString(str12);
        parcel.writeFloat(this.f66786t);
        parcel.writeFloat(this.f66787u);
        String str13 = this.f66788v;
        if (str13 == null) {
            str13 = "";
        }
        parcel.writeString(str13);
        String str14 = this.f66790x;
        if (str14 == null) {
            str14 = "";
        }
        parcel.writeString(str14);
        String str15 = this.f66792z;
        parcel.writeString(str15 != null ? str15 : "");
    }
}
