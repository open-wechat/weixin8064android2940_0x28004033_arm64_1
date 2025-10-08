package com.tencent.qbar;

import android.os.Parcel;
import android.os.Parcelable;
import gc5.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/qbar/ScanDecodeFrameData;", "Landroid/os/Parcelable;", "scan-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ScanDecodeFrameData implements Parcelable {
    public static final Parcelable.Creator<ScanDecodeFrameData> CREATOR = new h0();

    /* renamed from: d */
    public final byte[] f201855d;

    /* renamed from: e */
    public final int f201856e;

    /* renamed from: f */
    public final int f201857f;

    /* renamed from: g */
    public final int f201858g;

    public ScanDecodeFrameData(Parcel parcel) {
        o.g(parcel, "parcel");
        this.f201855d = parcel.createByteArray();
        this.f201856e = parcel.readInt();
        this.f201857f = parcel.readInt();
        this.f201858g = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeByteArray(this.f201855d);
        parcel.writeInt(this.f201856e);
        parcel.writeInt(this.f201857f);
        parcel.writeInt(this.f201858g);
    }
}
