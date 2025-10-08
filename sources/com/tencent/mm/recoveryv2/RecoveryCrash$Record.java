package com.tencent.mm.recoveryv2;

import android.os.Parcel;
import android.os.Parcelable;
import hr4.i;

/* loaded from: classes11.dex */
public class RecoveryCrash$Record implements Parcelable {
    public static final Parcelable.Creator<RecoveryCrash$Record> CREATOR = new i();

    /* renamed from: d */
    public int f181735d;

    /* renamed from: e */
    public long f181736e;

    /* renamed from: f */
    public String f181737f;

    public RecoveryCrash$Record(Parcel parcel) {
        this.f181735d = parcel.readInt();
        this.f181736e = parcel.readLong();
        this.f181737f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f181735d);
        parcel.writeLong(this.f181736e);
        parcel.writeString(this.f181737f);
    }
}
