package com.tencent.mm.miniutil;

import android.os.Parcel;
import android.os.Parcelable;
import xn0.a;

/* loaded from: classes6.dex */
public final class MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent implements Parcelable {
    public static final Parcelable.Creator<MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent> CREATOR = new a();

    /* renamed from: d */
    public final int f65096d;

    /* renamed from: e */
    public final String f65097e;

    public MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent(int i16, String str) {
        this.f65096d = i16;
        this.f65097e = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f65096d);
        parcel.writeString(this.f65097e);
    }

    public MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent(Parcel parcel) {
        this.f65096d = parcel.readInt();
        this.f65097e = parcel.readString();
    }
}
