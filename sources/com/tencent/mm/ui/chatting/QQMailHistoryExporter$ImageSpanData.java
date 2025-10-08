package com.tencent.mm.ui.chatting;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes15.dex */
public class QQMailHistoryExporter$ImageSpanData implements Parcelable {
    public static final Parcelable.Creator<QQMailHistoryExporter$ImageSpanData> CREATOR = new ya();

    /* renamed from: d */
    public int f186668d;

    /* renamed from: e */
    public int f186669e;

    /* renamed from: f */
    public String f186670f;

    /* renamed from: g */
    public int f186671g = 0;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f186668d);
        parcel.writeInt(this.f186669e);
        parcel.writeString(this.f186670f);
        parcel.writeInt(this.f186671g);
    }
}
