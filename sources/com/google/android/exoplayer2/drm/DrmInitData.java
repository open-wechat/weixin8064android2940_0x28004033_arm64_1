package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import c8.b;
import j9.d0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* loaded from: classes15.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new f8.a();

    /* renamed from: d, reason: collision with root package name */
    public final SchemeData[] f25724d;

    /* renamed from: e, reason: collision with root package name */
    public int f25725e;

    /* renamed from: f, reason: collision with root package name */
    public final int f25726f;

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public int f25727d;

        /* renamed from: e, reason: collision with root package name */
        public final UUID f25728e;

        /* renamed from: f, reason: collision with root package name */
        public final String f25729f;

        /* renamed from: g, reason: collision with root package name */
        public final String f25730g;

        /* renamed from: h, reason: collision with root package name */
        public final byte[] f25731h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f25732i;

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            this(uuid, str, str2, bArr, false);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return this.f25730g.equals(schemeData.f25730g) && d0.a(this.f25728e, schemeData.f25728e) && d0.a(this.f25729f, schemeData.f25729f) && Arrays.equals(this.f25731h, schemeData.f25731h);
        }

        public int hashCode() {
            if (this.f25727d == 0) {
                int iHashCode = this.f25728e.hashCode() * 31;
                String str = this.f25729f;
                this.f25727d = ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f25730g.hashCode()) * 31) + Arrays.hashCode(this.f25731h);
            }
            return this.f25727d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            UUID uuid = this.f25728e;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f25729f);
            parcel.writeString(this.f25730g);
            parcel.writeByteArray(this.f25731h);
            parcel.writeByte(this.f25732i ? (byte) 1 : (byte) 0);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr, boolean z16) {
            uuid.getClass();
            this.f25728e = uuid;
            this.f25729f = str;
            str2.getClass();
            this.f25730g = str2;
            bArr.getClass();
            this.f25731h = bArr;
            this.f25732i = z16;
        }

        public SchemeData(Parcel parcel) {
            this.f25728e = new UUID(parcel.readLong(), parcel.readLong());
            this.f25729f = parcel.readString();
            this.f25730g = parcel.readString();
            this.f25731h = parcel.createByteArray();
            this.f25732i = parcel.readByte() != 0;
        }
    }

    public DrmInitData(boolean z16, SchemeData... schemeDataArr) {
        schemeDataArr = z16 ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        Arrays.sort(schemeDataArr, this);
        for (int i16 = 1; i16 < schemeDataArr.length; i16++) {
            if (schemeDataArr[i16 - 1].f25728e.equals(schemeDataArr[i16].f25728e)) {
                throw new IllegalArgumentException("Duplicate data for uuid: " + schemeDataArr[i16].f25728e);
            }
        }
        this.f25724d = schemeDataArr;
        this.f25726f = schemeDataArr.length;
    }

    public DrmInitData a(String str) {
        boolean z16;
        SchemeData[] schemeDataArr = this.f25724d;
        int length = schemeDataArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                z16 = false;
                break;
            }
            if (!d0.a(schemeDataArr[i16].f25729f, str)) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (!z16) {
            return this;
        }
        int length2 = schemeDataArr.length;
        SchemeData[] schemeDataArr2 = new SchemeData[length2];
        for (int i17 = 0; i17 < length2; i17++) {
            SchemeData schemeData = schemeDataArr[i17];
            if (!d0.a(schemeData.f25729f, str)) {
                schemeData = new SchemeData(schemeData.f25728e, str, schemeData.f25730g, schemeData.f25731h, schemeData.f25732i);
            }
            schemeDataArr2[i17] = schemeData;
        }
        return new DrmInitData(true, schemeDataArr2);
    }

    @Override // java.util.Comparator
    public int compare(SchemeData schemeData, SchemeData schemeData2) {
        SchemeData schemeData3 = schemeData;
        SchemeData schemeData4 = schemeData2;
        UUID uuid = b.f20487b;
        if (uuid.equals(schemeData3.f25728e)) {
            return uuid.equals(schemeData4.f25728e) ? 0 : 1;
        }
        return schemeData3.f25728e.compareTo(schemeData4.f25728e);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DrmInitData.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f25724d, ((DrmInitData) obj).f25724d);
    }

    public int hashCode() {
        if (this.f25725e == 0) {
            this.f25725e = Arrays.hashCode(this.f25724d);
        }
        return this.f25725e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedArray(this.f25724d, 0);
    }

    public DrmInitData(Parcel parcel) {
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        this.f25724d = schemeDataArr;
        this.f25726f = schemeDataArr.length;
    }
}
