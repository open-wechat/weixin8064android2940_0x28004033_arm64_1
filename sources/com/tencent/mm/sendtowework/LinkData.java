package com.tencent.mm.sendtowework;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/LinkData;", "Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "CREATOR", "xt4/e", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class LinkData extends BaseDataToWeWork {
    public static final e CREATOR = new e(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f182687d;

    /* renamed from: e, reason: collision with root package name */
    public final String f182688e;

    /* renamed from: f, reason: collision with root package name */
    public final String f182689f;

    /* renamed from: g, reason: collision with root package name */
    public final String f182690g;

    public LinkData(String str, String str2, String str3, String str4) {
        this.f182687d = str;
        this.f182688e = str2;
        this.f182689f = str3;
        this.f182690g = str4;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f182687d);
        parcel.writeString(this.f182688e);
        parcel.writeString(this.f182689f);
        parcel.writeString(this.f182690g);
    }
}
