package com.tencent.mm.sendtowework;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/AppBrandData;", "Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "CREATOR", "xt4/a", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AppBrandData extends BaseDataToWeWork {
    public static final a CREATOR = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f182676d;

    /* renamed from: e, reason: collision with root package name */
    public final String f182677e;

    /* renamed from: f, reason: collision with root package name */
    public final String f182678f;

    /* renamed from: g, reason: collision with root package name */
    public final String f182679g;

    /* renamed from: h, reason: collision with root package name */
    public final String f182680h;

    /* renamed from: i, reason: collision with root package name */
    public final String f182681i;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f182682m;

    public AppBrandData(String str, String str2, String str3, String str4, String str5, String str6, Integer num) {
        this.f182676d = str;
        this.f182677e = str2;
        this.f182678f = str3;
        this.f182679g = str4;
        this.f182680h = str5;
        this.f182681i = str6;
        this.f182682m = num;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f182676d);
        parcel.writeString(this.f182677e);
        parcel.writeString(this.f182678f);
        parcel.writeString(this.f182679g);
        parcel.writeString(this.f182680h);
        parcel.writeString(this.f182681i);
        parcel.writeValue(this.f182682m);
    }
}
