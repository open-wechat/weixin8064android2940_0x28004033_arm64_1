package com.tencent.liteapp.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import qc.a;

/* loaded from: classes.dex */
public class WxaLiteAppIPCCallbackData implements Parcelable {
    public static final Parcelable.Creator<WxaLiteAppIPCCallbackData> CREATOR = new a();

    /* renamed from: d */
    public final boolean f27521d;

    /* renamed from: e */
    public final String f27522e;

    /* renamed from: f */
    public final String f27523f;

    public WxaLiteAppIPCCallbackData(Parcel parcel) {
        this.f27521d = false;
        this.f27522e = null;
        this.f27523f = null;
        this.f27521d = parcel.readInt() == 1;
        this.f27522e = parcel.readString();
        this.f27523f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f27521d ? 1 : 0);
        parcel.writeString(this.f27522e);
        parcel.writeString(this.f27523f);
    }
}
