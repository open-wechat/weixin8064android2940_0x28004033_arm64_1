package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes11.dex */
public class ConnectionConfiguration extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ConnectionConfiguration> CREATOR = new zzg();
    private final String name;
    private final int type;
    private final String zzi;
    private final int zzj;
    private final boolean zzk;
    private volatile boolean zzl;
    private volatile String zzm;
    private boolean zzn;
    private String zzo;

    public ConnectionConfiguration(String str, String str2, int i16, int i17, boolean z16, boolean z17, String str3, boolean z18, String str4) {
        this.name = str;
        this.zzi = str2;
        this.type = i16;
        this.zzj = i17;
        this.zzk = z16;
        this.zzl = z17;
        this.zzm = str3;
        this.zzn = z18;
        this.zzo = str4;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ConnectionConfiguration)) {
            return false;
        }
        ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) obj;
        return Objects.equal(this.name, connectionConfiguration.name) && Objects.equal(this.zzi, connectionConfiguration.zzi) && Objects.equal(Integer.valueOf(this.type), Integer.valueOf(connectionConfiguration.type)) && Objects.equal(Integer.valueOf(this.zzj), Integer.valueOf(connectionConfiguration.zzj)) && Objects.equal(Boolean.valueOf(this.zzk), Boolean.valueOf(connectionConfiguration.zzk)) && Objects.equal(Boolean.valueOf(this.zzn), Boolean.valueOf(connectionConfiguration.zzn));
    }

    public int hashCode() {
        return Objects.hashCode(this.name, this.zzi, Integer.valueOf(this.type), Integer.valueOf(this.zzj), Boolean.valueOf(this.zzk), Boolean.valueOf(this.zzn));
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ConnectionConfiguration[ ");
        String strValueOf = String.valueOf(this.name);
        sb6.append(strValueOf.length() != 0 ? "mName=".concat(strValueOf) : new String("mName="));
        String strValueOf2 = String.valueOf(this.zzi);
        sb6.append(strValueOf2.length() != 0 ? ", mAddress=".concat(strValueOf2) : new String(", mAddress="));
        int i16 = this.type;
        StringBuilder sb7 = new StringBuilder(19);
        sb7.append(", mType=");
        sb7.append(i16);
        sb6.append(sb7.toString());
        int i17 = this.zzj;
        StringBuilder sb8 = new StringBuilder(19);
        sb8.append(", mRole=");
        sb8.append(i17);
        sb6.append(sb8.toString());
        boolean z16 = this.zzk;
        StringBuilder sb9 = new StringBuilder(16);
        sb9.append(", mEnabled=");
        sb9.append(z16);
        sb6.append(sb9.toString());
        boolean z17 = this.zzl;
        StringBuilder sb10 = new StringBuilder(20);
        sb10.append(", mIsConnected=");
        sb10.append(z17);
        sb6.append(sb10.toString());
        String strValueOf3 = String.valueOf(this.zzm);
        sb6.append(strValueOf3.length() != 0 ? ", mPeerNodeId=".concat(strValueOf3) : new String(", mPeerNodeId="));
        boolean z18 = this.zzn;
        StringBuilder sb11 = new StringBuilder(21);
        sb11.append(", mBtlePriority=");
        sb11.append(z18);
        sb6.append(sb11.toString());
        String strValueOf4 = String.valueOf(this.zzo);
        sb6.append(strValueOf4.length() != 0 ? ", mNodeId=".concat(strValueOf4) : new String(", mNodeId="));
        sb6.append("]");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzi, false);
        SafeParcelWriter.writeInt(parcel, 4, this.type);
        SafeParcelWriter.writeInt(parcel, 5, this.zzj);
        SafeParcelWriter.writeBoolean(parcel, 6, this.zzk);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzl);
        SafeParcelWriter.writeString(parcel, 8, this.zzm, false);
        SafeParcelWriter.writeBoolean(parcel, 9, this.zzn);
        SafeParcelWriter.writeString(parcel, 10, this.zzo, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
