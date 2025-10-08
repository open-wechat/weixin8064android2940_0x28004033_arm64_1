package com.tencent.mm.xcompat.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public class LinearLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<LinearLayoutManager$SavedState> CREATOR = new d0();

    /* renamed from: d */
    public int f201007d;

    /* renamed from: e */
    public int f201008e;

    /* renamed from: f */
    public boolean f201009f;

    public LinearLayoutManager$SavedState(Parcel parcel) {
        this.f201007d = parcel.readInt();
        this.f201008e = parcel.readInt();
        this.f201009f = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f201007d);
        parcel.writeInt(this.f201008e);
        parcel.writeInt(this.f201009f ? 1 : 0);
    }

    public LinearLayoutManager$SavedState(LinearLayoutManager$SavedState linearLayoutManager$SavedState) {
        this.f201007d = linearLayoutManager$SavedState.f201007d;
        this.f201008e = linearLayoutManager$SavedState.f201008e;
        this.f201009f = linearLayoutManager$SavedState.f201009f;
    }
}
