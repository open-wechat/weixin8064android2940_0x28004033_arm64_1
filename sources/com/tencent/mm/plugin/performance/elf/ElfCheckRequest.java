package com.tencent.mm.plugin.performance.elf;

import android.os.Parcel;
import android.os.Parcelable;
import oe3.d;

/* loaded from: classes6.dex */
public class ElfCheckRequest implements Parcelable {
    public static final Parcelable.Creator<ElfCheckRequest> CREATOR = new d();

    /* renamed from: d */
    public long f144165d;

    public ElfCheckRequest() {
        this.f144165d = 0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f144165d);
    }

    public ElfCheckRequest(Parcel parcel) {
        this.f144165d = 0L;
        this.f144165d = parcel.readLong();
    }
}
