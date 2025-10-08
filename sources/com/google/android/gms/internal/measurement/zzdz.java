package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes11.dex */
public final class zzdz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdz> CREATOR = new zzea();
    public final String packageName;
    public final String zzadm;
    public final String zzado;
    public final long zzads;
    public final String zzadt;
    public final long zzadu;
    public final long zzadv;
    public final boolean zzadw;
    public final long zzadx;
    public final boolean zzady;
    public final boolean zzadz;
    public final String zzaek;
    public final boolean zzael;
    public final long zzaem;
    public final int zzaen;
    public final boolean zzaeo;
    public final String zzth;

    public zzdz(String str, String str2, String str3, long j16, String str4, long j17, long j18, String str5, boolean z16, boolean z17, String str6, long j19, long j26, int i16, boolean z18, boolean z19, boolean z26) {
        Preconditions.checkNotEmpty(str);
        this.packageName = str;
        this.zzadm = TextUtils.isEmpty(str2) ? null : str2;
        this.zzth = str3;
        this.zzads = j16;
        this.zzadt = str4;
        this.zzadu = j17;
        this.zzadv = j18;
        this.zzaek = str5;
        this.zzadw = z16;
        this.zzael = z17;
        this.zzado = str6;
        this.zzadx = j19;
        this.zzaem = j26;
        this.zzaen = i16;
        this.zzady = z18;
        this.zzadz = z19;
        this.zzaeo = z26;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.packageName, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzadm, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzth, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzadt, false);
        SafeParcelWriter.writeLong(parcel, 6, this.zzadu);
        SafeParcelWriter.writeLong(parcel, 7, this.zzadv);
        SafeParcelWriter.writeString(parcel, 8, this.zzaek, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzadw);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzael);
        SafeParcelWriter.writeLong(parcel, 11, this.zzads);
        SafeParcelWriter.writeString(parcel, 12, this.zzado, false);
        SafeParcelWriter.writeLong(parcel, 13, this.zzadx);
        SafeParcelWriter.writeLong(parcel, 14, this.zzaem);
        SafeParcelWriter.writeInt(parcel, 15, this.zzaen);
        SafeParcelWriter.writeBoolean(parcel, 16, this.zzady);
        SafeParcelWriter.writeBoolean(parcel, 17, this.zzadz);
        SafeParcelWriter.writeBoolean(parcel, 18, this.zzaeo);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzdz(String str, String str2, String str3, String str4, long j16, long j17, String str5, boolean z16, boolean z17, long j18, String str6, long j19, long j26, int i16, boolean z18, boolean z19, boolean z26) {
        this.packageName = str;
        this.zzadm = str2;
        this.zzth = str3;
        this.zzads = j18;
        this.zzadt = str4;
        this.zzadu = j16;
        this.zzadv = j17;
        this.zzaek = str5;
        this.zzadw = z16;
        this.zzael = z17;
        this.zzado = str6;
        this.zzadx = j19;
        this.zzaem = j26;
        this.zzaen = i16;
        this.zzady = z18;
        this.zzadz = z19;
        this.zzaeo = z26;
    }
}
