package com.tencent.mm.sendtowework;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.d;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/ImgData;", "Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "CREATOR", "xt4/d", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ImgData extends BaseDataToWeWork {
    public static final d CREATOR = new d(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f182686d;

    public ImgData(String str) {
        this.f182686d = str;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f182686d);
    }
}
