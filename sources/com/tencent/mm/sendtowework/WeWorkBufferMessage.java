package com.tencent.mm.sendtowework;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import xt4.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sendtowework/WeWorkBufferMessage;", "Lcom/tencent/mm/sendtowework/BaseDataToWeWork;", "CREATOR", "xt4/i", "wechat-internal-support_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class WeWorkBufferMessage extends BaseDataToWeWork {
    public static final i CREATOR = new i(null);

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f182698d;

    public WeWorkBufferMessage(byte[] bArr) {
        this.f182698d = bArr;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.sendtowework.BaseDataToWeWork, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeByteArray(this.f182698d);
    }
}
