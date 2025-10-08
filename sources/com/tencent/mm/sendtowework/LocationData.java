package com.tencent.mm.sendtowework;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.f;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/LocationData;", "Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "CREATOR", "xt4/f", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class LocationData extends BaseDataToWeWork {
    public static final f CREATOR = new f(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f182691d;

    /* renamed from: e, reason: collision with root package name */
    public final String f182692e;

    /* renamed from: f, reason: collision with root package name */
    public final Double f182693f;

    /* renamed from: g, reason: collision with root package name */
    public final Double f182694g;

    /* renamed from: h, reason: collision with root package name */
    public final Double f182695h;

    public LocationData(String str, String str2, Double d16, Double d17, Double d18) {
        this.f182691d = str;
        this.f182692e = str2;
        this.f182693f = d16;
        this.f182694g = d17;
        this.f182695h = d18;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f182691d);
        parcel.writeString(this.f182692e);
        parcel.writeValue(this.f182693f);
        parcel.writeValue(this.f182694g);
        parcel.writeValue(this.f182695h);
    }
}
