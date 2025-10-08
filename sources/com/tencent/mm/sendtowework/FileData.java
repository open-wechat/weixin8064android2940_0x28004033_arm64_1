package com.tencent.mm.sendtowework;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/FileData;", "Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "CREATOR", "xt4/c", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class FileData extends BaseDataToWeWork {
    public static final c CREATOR = new c(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f182683d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f182684e;

    /* renamed from: f, reason: collision with root package name */
    public final String f182685f;

    public FileData(String str, Long l16, String str2) {
        this.f182683d = str;
        this.f182684e = l16;
        this.f182685f = str2;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f182683d);
        parcel.writeValue(this.f182684e);
        parcel.writeString(this.f182685f);
    }
}
