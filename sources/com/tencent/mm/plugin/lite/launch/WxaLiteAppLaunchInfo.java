package com.tencent.mm.plugin.lite.launch;

import android.os.Parcel;
import android.os.Parcelable;
import g03.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/launch/WxaLiteAppLaunchInfo;", "Landroid/os/Parcelable;", "CREATOR", "g03/a", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class WxaLiteAppLaunchInfo implements Parcelable {
    public static final a CREATOR = new a(null);

    /* renamed from: d */
    public String f135261d;

    /* renamed from: e */
    public String f135262e;

    /* renamed from: f */
    public String f135263f;

    /* renamed from: g */
    public String f135264g;

    /* renamed from: h */
    public String f135265h;

    /* renamed from: i */
    public final String f135266i;

    /* renamed from: m */
    public long f135267m;

    public WxaLiteAppLaunchInfo() {
        this.f135261d = "";
        this.f135262e = "";
        this.f135263f = "";
        this.f135264g = "";
        this.f135265h = "";
        this.f135266i = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "appId:" + this.f135261d + " \n pkgPath: " + this.f135262e + " signatureKey :xxx";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeString(this.f135261d);
        dest.writeString(this.f135262e);
        dest.writeString(this.f135263f);
        dest.writeString(this.f135264g);
        dest.writeString(this.f135265h);
        dest.writeString(this.f135266i);
        dest.writeLong(this.f135267m);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WxaLiteAppLaunchInfo(Parcel parcel) {
        this();
        o.g(parcel, "parcel");
        String string = parcel.readString();
        this.f135261d = string == null ? "" : string;
        this.f135262e = parcel.readString();
        this.f135263f = parcel.readString();
        this.f135264g = parcel.readString();
        this.f135265h = parcel.readString();
        this.f135266i = parcel.readString();
        this.f135267m = parcel.readLong();
    }
}
