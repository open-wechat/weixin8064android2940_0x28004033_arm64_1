package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes11.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new zzd();
    private final int zzh;
    private final long zzi;
    private final String zzj;
    private final int zzk;
    private final int zzl;
    private final String zzm;

    public AccountChangeEvent(int i16, long j16, String str, int i17, int i18, String str2) {
        this.zzh = i16;
        this.zzi = j16;
        this.zzj = (String) Preconditions.checkNotNull(str);
        this.zzk = i17;
        this.zzl = i18;
        this.zzm = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AccountChangeEvent) {
            AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
            if (this.zzh == accountChangeEvent.zzh && this.zzi == accountChangeEvent.zzi && Objects.equal(this.zzj, accountChangeEvent.zzj) && this.zzk == accountChangeEvent.zzk && this.zzl == accountChangeEvent.zzl && Objects.equal(this.zzm, accountChangeEvent.zzm)) {
                return true;
            }
        }
        return false;
    }

    public String getAccountName() {
        return this.zzj;
    }

    public String getChangeData() {
        return this.zzm;
    }

    public int getChangeType() {
        return this.zzk;
    }

    public int getEventIndex() {
        return this.zzl;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zzh), Long.valueOf(this.zzi), this.zzj, Integer.valueOf(this.zzk), Integer.valueOf(this.zzl), this.zzm);
    }

    public String toString() {
        int i16 = this.zzk;
        String str = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        String str2 = this.zzj;
        String str3 = this.zzm;
        int i17 = this.zzl;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 91 + str.length() + String.valueOf(str3).length());
        sb6.append("AccountChangeEvent {accountName = ");
        sb6.append(str2);
        sb6.append(", changeType = ");
        sb6.append(str);
        sb6.append(", changeData = ");
        sb6.append(str3);
        sb6.append(", eventIndex = ");
        sb6.append(i17);
        sb6.append("}");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zzh);
        SafeParcelWriter.writeLong(parcel, 2, this.zzi);
        SafeParcelWriter.writeString(parcel, 3, this.zzj, false);
        SafeParcelWriter.writeInt(parcel, 4, this.zzk);
        SafeParcelWriter.writeInt(parcel, 5, this.zzl);
        SafeParcelWriter.writeString(parcel, 6, this.zzm, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public AccountChangeEvent(long j16, String str, int i16, int i17, String str2) {
        this.zzh = 1;
        this.zzi = j16;
        this.zzj = (String) Preconditions.checkNotNull(str);
        this.zzk = i16;
        this.zzl = i17;
        this.zzm = str2;
    }
}
