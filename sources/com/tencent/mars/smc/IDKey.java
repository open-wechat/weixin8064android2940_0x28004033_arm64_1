package com.tencent.mars.smc;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class IDKey implements Parcelable {
    public static final Parcelable.Creator<IDKey> CREATOR = new Parcelable.Creator<IDKey>() { // from class: com.tencent.mars.smc.IDKey.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IDKey createFromParcel(Parcel parcel) {
            return new IDKey(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IDKey[] newArray(int i16) {
            return new IDKey[i16];
        }
    };

    /* renamed from: id, reason: collision with root package name */
    private long f33952id;
    private long key;
    private long value;

    public IDKey(int i16, int i17) {
        this(i16, i17, 1);
    }

    public long GetID() {
        return this.f33952id;
    }

    public long GetKey() {
        return this.key;
    }

    public long GetValue() {
        return this.value;
    }

    public void SetID(int i16) {
        this.f33952id = i16;
    }

    public void SetKey(int i16) {
        this.key = i16;
    }

    public void SetValue(long j16) {
        this.value = j16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f33952id);
        parcel.writeLong(this.key);
        parcel.writeLong(this.value);
    }

    public IDKey(int i16, int i17, int i18) {
        this.f33952id = i16;
        this.key = i17;
        this.value = i18;
    }

    public IDKey(long j16, long j17, long j18) {
        this.f33952id = j16;
        this.key = j17;
        this.value = j18;
    }

    public IDKey() {
        this.f33952id = 0L;
        this.key = 0L;
        this.value = 0L;
    }

    public IDKey(Parcel parcel) {
        this.f33952id = parcel.readLong();
        this.key = parcel.readLong();
        this.value = parcel.readLong();
    }
}
