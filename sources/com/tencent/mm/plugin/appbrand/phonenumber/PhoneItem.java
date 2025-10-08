package com.tencent.mm.plugin.appbrand.phonenumber;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lb1.m0;
import lb1.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/phonenumber/PhoneItem;", "Landroid/os/Parcelable;", "lb1/m0", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class PhoneItem implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f82302d;

    /* renamed from: e, reason: collision with root package name */
    public final String f82303e;

    /* renamed from: f, reason: collision with root package name */
    public final String f82304f;

    /* renamed from: g, reason: collision with root package name */
    public final String f82305g;

    /* renamed from: h, reason: collision with root package name */
    public final String f82306h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f82307i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f82308m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f82309n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f82310o;

    /* renamed from: p, reason: collision with root package name */
    public final String f82311p;

    /* renamed from: q, reason: collision with root package name */
    public static final m0 f82301q = new m0(null);
    public static final Parcelable.Creator<PhoneItem> CREATOR = new n0();

    public PhoneItem(String mobile, String showMobile, String encryptedData, String iv5, String cloud_id, boolean z16, boolean z17, boolean z18, boolean z19, String data) {
        o.g(mobile, "mobile");
        o.g(showMobile, "showMobile");
        o.g(encryptedData, "encryptedData");
        o.g(iv5, "iv");
        o.g(cloud_id, "cloud_id");
        o.g(data, "data");
        this.f82302d = mobile;
        this.f82303e = showMobile;
        this.f82304f = encryptedData;
        this.f82305g = iv5;
        this.f82306h = cloud_id;
        this.f82307i = z16;
        this.f82308m = z17;
        this.f82309n = z18;
        this.f82310o = z19;
        this.f82311p = data;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PhoneItem)) {
            return super.equals(obj);
        }
        PhoneItem phoneItem = (PhoneItem) obj;
        return o.b(phoneItem.f82302d, this.f82302d) && phoneItem.f82309n == this.f82309n;
    }

    public int hashCode() {
        return (((((((((((((((((this.f82302d.hashCode() * 31) + this.f82303e.hashCode()) * 31) + this.f82304f.hashCode()) * 31) + this.f82305g.hashCode()) * 31) + this.f82306h.hashCode()) * 31) + Boolean.hashCode(this.f82307i)) * 31) + Boolean.hashCode(this.f82308m)) * 31) + Boolean.hashCode(this.f82309n)) * 31) + Boolean.hashCode(this.f82310o)) * 31) + this.f82311p.hashCode();
    }

    public String toString() {
        return "PhoneItem(mobile=" + this.f82302d + ", showMobile=" + this.f82303e + ", encryptedData=" + this.f82304f + ", iv=" + this.f82305g + ", cloud_id=" + this.f82306h + ", needAuth=" + this.f82307i + ", allowSendSms=" + this.f82308m + ", isWechat=" + this.f82309n + ", isCheck=" + this.f82310o + ", data=" + this.f82311p + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f82302d);
        out.writeString(this.f82303e);
        out.writeString(this.f82304f);
        out.writeString(this.f82305g);
        out.writeString(this.f82306h);
        out.writeInt(this.f82307i ? 1 : 0);
        out.writeInt(this.f82308m ? 1 : 0);
        out.writeInt(this.f82309n ? 1 : 0);
        out.writeInt(this.f82310o ? 1 : 0);
        out.writeString(this.f82311p);
    }

    public /* synthetic */ PhoneItem(String str, String str2, String str3, String str4, String str5, boolean z16, boolean z17, boolean z18, boolean z19, String str6, int i16, i iVar) {
        this(str, str2, str3, str4, (i16 & 16) != 0 ? "" : str5, (i16 & 32) != 0 ? false : z16, (i16 & 64) != 0 ? true : z17, (i16 & 128) != 0 ? false : z18, (i16 & 256) != 0 ? false : z19, (i16 & 512) != 0 ? "" : str6);
    }
}
