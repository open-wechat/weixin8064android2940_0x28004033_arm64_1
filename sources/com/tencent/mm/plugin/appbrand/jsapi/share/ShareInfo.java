package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes7.dex */
public class ShareInfo implements Parcelable {
    public static final Parcelable.Creator<ShareInfo> CREATOR = new l2();

    /* renamed from: d */
    public final String f78197d;

    /* renamed from: e */
    public final String f78198e;

    public ShareInfo(String str, String str2) {
        this.f78197d = str;
        this.f78198e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f78197d);
        parcel.writeString(this.f78198e);
    }

    public ShareInfo(Parcel parcel, l2 l2Var) {
        this.f78197d = parcel.readString();
        this.f78198e = parcel.readString();
    }
}
