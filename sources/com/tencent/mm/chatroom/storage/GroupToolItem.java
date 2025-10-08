package com.tencent.mm.chatroom.storage;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.x8;
import rm.f;

/* loaded from: classes7.dex */
public class GroupToolItem implements Parcelable {
    public static final Parcelable.Creator<GroupToolItem> CREATOR = new f();

    /* renamed from: d, reason: collision with root package name */
    public String f60756d;

    /* renamed from: e, reason: collision with root package name */
    public String f60757e;

    /* renamed from: f, reason: collision with root package name */
    public long f60758f;

    public GroupToolItem() {
        this.f60756d = "";
        this.f60757e = "";
        this.f60758f = 0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj != null && x8.D0(((GroupToolItem) obj).f60756d, this.f60756d);
    }

    public String toString() {
        return "GroupToolItem{username='" + this.f60756d + "', path='" + this.f60757e + "', updateTime=" + this.f60758f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f60756d);
        parcel.writeString(this.f60757e);
        parcel.writeLong(this.f60758f);
    }

    public GroupToolItem(String str, String str2) {
        this.f60758f = 0L;
        this.f60756d = str;
        this.f60757e = str2;
    }

    public GroupToolItem(String str, String str2, long j16) {
        this.f60756d = str;
        this.f60757e = str2;
        this.f60758f = j16;
    }

    public GroupToolItem(Parcel parcel) {
        this.f60756d = "";
        this.f60757e = "";
        this.f60758f = 0L;
        this.f60756d = parcel.readString();
        this.f60757e = parcel.readString();
        this.f60758f = parcel.readLong();
    }
}
