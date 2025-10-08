package com.tencent.mm.plugin.wepkg.event;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class LiteInfoUpdateCompleteNotify implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f178114d;

    public LiteInfoUpdateCompleteNotify(String str) {
        this.f178114d = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f178114d);
    }
}
