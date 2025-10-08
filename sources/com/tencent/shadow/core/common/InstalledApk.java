package com.tencent.shadow.core.common;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;

/* loaded from: classes11.dex */
public class InstalledApk implements Parcelable {
    public static final Parcelable.Creator<InstalledApk> CREATOR = new Parcelable.Creator<InstalledApk>() { // from class: com.tencent.shadow.core.common.InstalledApk.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstalledApk createFromParcel(Parcel parcel) {
            return new InstalledApk(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public InstalledApk[] newArray(int i16) {
            return new InstalledApk[i16];
        }
    };
    public final ParcelFileDescriptor apkFd;
    public final String apkFilePath;
    public final String libraryPath;
    public final String oDexPath;
    public final byte[] parcelExtras;

    public InstalledApk(String str, String str2, String str3) {
        this(str, str2, str3, (byte[]) null);
    }

    public synchronized void closeIfNeeded() {
        ParcelFileDescriptor parcelFileDescriptor = this.apkFd;
        if (parcelFileDescriptor != null) {
            parcelFileDescriptor.close();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("InstalledApk{apkFilePath='");
        sb6.append(this.apkFilePath);
        sb6.append("',\n apkFd=");
        sb6.append(this.apkFd);
        sb6.append(",\n oDexPath='");
        sb6.append(this.oDexPath);
        sb6.append("',\n libraryPath='");
        sb6.append(this.libraryPath);
        sb6.append("',\n parcelExtras=Array(bytes=");
        byte[] bArr = this.parcelExtras;
        sb6.append(bArr == null ? "null" : Integer.valueOf(bArr.length));
        sb6.append(")}");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.apkFilePath);
        parcel.writeParcelable(this.apkFd, i16);
        parcel.writeString(this.oDexPath);
        parcel.writeString(this.libraryPath);
        byte[] bArr = this.parcelExtras;
        parcel.writeInt(bArr == null ? 0 : bArr.length);
        byte[] bArr2 = this.parcelExtras;
        if (bArr2 != null) {
            parcel.writeByteArray(bArr2);
        }
    }

    public InstalledApk(ParcelFileDescriptor parcelFileDescriptor, String str, String str2) {
        this(parcelFileDescriptor, str, str2, (byte[]) null);
    }

    public InstalledApk(ParcelFileDescriptor parcelFileDescriptor, String str, String str2, byte[] bArr) {
        this.apkFilePath = null;
        this.apkFd = parcelFileDescriptor;
        this.oDexPath = str;
        this.libraryPath = str2;
        this.parcelExtras = bArr;
    }

    public InstalledApk(String str, String str2, String str3, byte[] bArr) {
        this.apkFilePath = str;
        this.apkFd = null;
        this.oDexPath = str2;
        this.libraryPath = str3;
        this.parcelExtras = bArr;
    }

    public InstalledApk(Parcel parcel) {
        this.apkFilePath = parcel.readString();
        this.apkFd = (ParcelFileDescriptor) parcel.readParcelable(ParcelFileDescriptor.class.getClassLoader());
        this.oDexPath = parcel.readString();
        this.libraryPath = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            this.parcelExtras = new byte[i16];
        } else {
            this.parcelExtras = null;
        }
        byte[] bArr = this.parcelExtras;
        if (bArr != null) {
            parcel.readByteArray(bArr);
        }
    }
}
