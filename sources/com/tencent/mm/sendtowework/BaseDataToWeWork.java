package com.tencent.mm.sendtowework;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "Landroid/os/Parcelable;", "CREATOR", "xt4/b", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class BaseDataToWeWork implements Parcelable {
    public static final b CREATOR = new b(null);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
    }
}
