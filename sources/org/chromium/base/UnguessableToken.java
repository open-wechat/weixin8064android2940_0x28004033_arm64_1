package org.chromium.base;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class UnguessableToken implements Parcelable {
    public static final Parcelable.Creator<UnguessableToken> CREATOR = new Parcelable.Creator<UnguessableToken>() { // from class: org.chromium.base.UnguessableToken.1
        @Override // android.os.Parcelable.Creator
        public UnguessableToken createFromParcel(Parcel parcel) {
            long j16 = parcel.readLong();
            long j17 = parcel.readLong();
            if (j16 == 0 || j17 == 0) {
                return null;
            }
            return new UnguessableToken(j16, j17);
        }

        @Override // android.os.Parcelable.Creator
        public UnguessableToken[] newArray(int i16) {
            return new UnguessableToken[i16];
        }
    };
    private final long mHigh;
    private final long mLow;

    private static UnguessableToken create(long j16, long j17) {
        return new UnguessableToken(j16, j17);
    }

    private UnguessableToken parcelAndUnparcelForTesting() {
        Parcel parcelObtain = Parcel.obtain();
        writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        UnguessableToken unguessableTokenCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return unguessableTokenCreateFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UnguessableToken unguessableToken = (UnguessableToken) obj;
        return unguessableToken.mHigh == this.mHigh && unguessableToken.mLow == this.mLow;
    }

    public long getHighForSerialization() {
        return this.mHigh;
    }

    public long getLowForSerialization() {
        return this.mLow;
    }

    public int hashCode() {
        long j16 = this.mLow;
        long j17 = this.mHigh;
        return (((int) (j16 ^ (j16 >>> 32))) * 31) + ((int) ((j17 >>> 32) ^ j17));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.mHigh);
        parcel.writeLong(this.mLow);
    }

    private UnguessableToken(long j16, long j17) {
        this.mHigh = j16;
        this.mLow = j17;
    }
}
