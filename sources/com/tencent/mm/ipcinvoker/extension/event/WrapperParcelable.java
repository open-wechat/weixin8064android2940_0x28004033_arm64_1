package com.tencent.mm.ipcinvoker.extension.event;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.extension.c;

/* loaded from: classes6.dex */
class WrapperParcelable implements Parcelable {
    public static final Parcelable.Creator<WrapperParcelable> CREATOR = new a();

    /* renamed from: d */
    public Object f64350d;

    public WrapperParcelable(a aVar) {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        com.tencent.mm.ipcinvoker.extension.a aVarB;
        Object obj = this.f64350d;
        if (obj == null || (aVarB = c.b(obj)) == null) {
            parcel.writeInt(1);
            return;
        }
        parcel.writeInt(1);
        parcel.writeString(aVarB.getName());
        aVarB.c(this.f64350d, parcel);
    }
}
