package com.tencent.mm.plugin.websearch.api.circlesearch;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nh4.a;
import nh4.b;
import oh5.l;
import ph5.c1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/websearch/api/circlesearch/CircleSearchInfo;", "Landroid/os/Parcelable;", "nh4/a", "websearch-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class CircleSearchInfo implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final Integer f171452d;

    /* renamed from: e, reason: collision with root package name */
    public final String f171453e;

    /* renamed from: f, reason: collision with root package name */
    public final String f171454f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f171455g;

    /* renamed from: h, reason: collision with root package name */
    public final String f171456h;

    /* renamed from: i, reason: collision with root package name */
    public final String f171457i;

    /* renamed from: m, reason: collision with root package name */
    public final String f171458m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f171459n;

    /* renamed from: o, reason: collision with root package name */
    public final String f171460o;

    /* renamed from: p, reason: collision with root package name */
    public final String f171461p;

    /* renamed from: q, reason: collision with root package name */
    public final String f171462q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f171463r;

    /* renamed from: s, reason: collision with root package name */
    public static final a f171451s = new a(null);
    public static final Parcelable.Creator<CircleSearchInfo> CREATOR = new b();

    public CircleSearchInfo(Integer num, String str, String str2, Boolean bool, String str3, String str4, String str5, Integer num2, String str6, String str7, String str8, Integer num3) {
        this.f171452d = num;
        this.f171453e = str;
        this.f171454f = str2;
        this.f171455g = bool;
        this.f171456h = str3;
        this.f171457i = str4;
        this.f171458m = str5;
        this.f171459n = num2;
        this.f171460o = str6;
        this.f171461p = str7;
        this.f171462q = str8;
        this.f171463r = num3;
    }

    public final String a(String sessionId, int i16) {
        o.g(sessionId, "sessionId");
        return "," + this.f171463r + ",0,0," + sessionId + ',' + i16 + ',' + System.currentTimeMillis() + ',' + this.f171456h + ',' + this.f171461p + ',' + this.f171462q + ',' + this.f171459n;
    }

    public final Map b() {
        return c1.j(new l("searchScene", this.f171452d), new l("parentSearchId", this.f171453e), new l("thirdExtInfo", this.f171454f), new l("skipImageUploading", this.f171455g), new l("recommendQuery", this.f171456h), new l("imageUrl", this.f171457i), new l("base64ImageData", this.f171458m), new l("reportInfoFor33399", this.f171460o));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CircleSearchInfo)) {
            return false;
        }
        CircleSearchInfo circleSearchInfo = (CircleSearchInfo) obj;
        return o.b(this.f171452d, circleSearchInfo.f171452d) && o.b(this.f171453e, circleSearchInfo.f171453e) && o.b(this.f171454f, circleSearchInfo.f171454f) && o.b(this.f171455g, circleSearchInfo.f171455g) && o.b(this.f171456h, circleSearchInfo.f171456h) && o.b(this.f171457i, circleSearchInfo.f171457i) && o.b(this.f171458m, circleSearchInfo.f171458m) && o.b(this.f171459n, circleSearchInfo.f171459n) && o.b(this.f171460o, circleSearchInfo.f171460o) && o.b(this.f171461p, circleSearchInfo.f171461p) && o.b(this.f171462q, circleSearchInfo.f171462q) && o.b(this.f171463r, circleSearchInfo.f171463r);
    }

    public int hashCode() {
        Integer num = this.f171452d;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f171453e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f171454f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f171455g;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.f171456h;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f171457i;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f171458m;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.f171459n;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str6 = this.f171460o;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f171461p;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f171462q;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num3 = this.f171463r;
        return iHashCode11 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "CircleSearchInfo(searchScene=" + this.f171452d + ", parentSearchId=" + this.f171453e + ", extInfo=" + this.f171454f + ", skipImageUploading=" + this.f171455g + ", recommendQuery=" + this.f171456h + ", imageUrl=" + this.f171457i + ", base64ImageData=" + this.f171458m + ", recommendQueryPullType=" + this.f171459n + ", reportInfoFor33399=" + this.f171460o + ", reportSearchStatusInfoFor34875=" + this.f171461p + ", reportExtInfoFor34875=" + this.f171462q + ", enterScene=" + this.f171463r + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        int iIntValue = 0;
        Integer num = this.f171452d;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        out.writeString(this.f171453e);
        out.writeString(this.f171454f);
        Boolean bool = this.f171455g;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        out.writeString(this.f171456h);
        out.writeString(this.f171457i);
        out.writeString(this.f171458m);
        Integer num2 = this.f171459n;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
        out.writeString(this.f171460o);
        out.writeString(this.f171461p);
        out.writeString(this.f171462q);
        Integer num3 = this.f171463r;
        if (num3 != null) {
            out.writeInt(1);
            iIntValue = num3.intValue();
        }
        out.writeInt(iIntValue);
    }
}
