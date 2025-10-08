package com.tencent.mm.plugin.wepkg.event;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class DownloadBigPkgCompleteNotify implements Parcelable {
    public static final Parcelable.Creator<DownloadBigPkgCompleteNotify> CREATOR = new a();

    /* renamed from: d */
    public final String f178109d;

    /* renamed from: e */
    public final boolean f178110e;

    /* renamed from: f */
    public final boolean f178111f;

    public DownloadBigPkgCompleteNotify(String str, boolean z16, boolean z17) {
        this.f178109d = str;
        this.f178110e = z16;
        this.f178111f = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178109d);
        parcel.writeInt(this.f178110e ? 1 : 0);
        parcel.writeInt(this.f178111f ? 1 : 0);
    }

    public DownloadBigPkgCompleteNotify(Parcel parcel, a aVar) {
        this.f178109d = parcel.readString();
        this.f178110e = parcel.readInt() == 1;
        this.f178111f = parcel.readInt() == 1;
    }
}
