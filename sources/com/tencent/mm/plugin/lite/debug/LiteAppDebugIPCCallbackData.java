package com.tencent.mm.plugin.lite.debug;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
class LiteAppDebugIPCCallbackData implements Parcelable {
    public static final Parcelable.Creator<LiteAppDebugIPCCallbackData> CREATOR = new c();

    /* renamed from: d */
    public String f134958d;

    public LiteAppDebugIPCCallbackData() {
        this.f134958d = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f134958d);
    }

    public LiteAppDebugIPCCallbackData(Parcel parcel) {
        this.f134958d = null;
        this.f134958d = parcel.readString();
    }
}
