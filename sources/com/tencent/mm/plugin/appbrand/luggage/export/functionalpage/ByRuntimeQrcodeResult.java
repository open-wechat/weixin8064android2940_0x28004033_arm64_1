package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class ByRuntimeQrcodeResult implements Parcelable {
    public static final Parcelable.Creator<ByRuntimeQrcodeResult> CREATOR = new a();

    /* renamed from: d */
    public final String f80655d;

    /* renamed from: e */
    public final String f80656e;

    public ByRuntimeQrcodeResult(String str, String str2) {
        this.f80655d = str;
        this.f80656e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f80655d);
        parcel.writeString(this.f80656e);
    }

    public ByRuntimeQrcodeResult(Parcel parcel) {
        this.f80655d = parcel.readString();
        this.f80656e = parcel.readString();
    }
}
