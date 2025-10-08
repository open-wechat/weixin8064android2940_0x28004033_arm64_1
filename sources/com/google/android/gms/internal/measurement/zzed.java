package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes11.dex */
public final class zzed extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzed> CREATOR = new zzee();
    public boolean active;
    public long creationTimestamp;
    public String origin;
    public String packageName;
    public long timeToLive;
    public String triggerEventName;
    public long triggerTimeout;
    public zzjx zzaep;
    public zzeu zzaeq;
    public zzeu zzaer;
    public zzeu zzaes;

    public zzed(zzed zzedVar) {
        Preconditions.checkNotNull(zzedVar);
        this.packageName = zzedVar.packageName;
        this.origin = zzedVar.origin;
        this.zzaep = zzedVar.zzaep;
        this.creationTimestamp = zzedVar.creationTimestamp;
        this.active = zzedVar.active;
        this.triggerEventName = zzedVar.triggerEventName;
        this.zzaeq = zzedVar.zzaeq;
        this.triggerTimeout = zzedVar.triggerTimeout;
        this.zzaer = zzedVar.zzaer;
        this.timeToLive = zzedVar.timeToLive;
        this.zzaes = zzedVar.zzaes;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.packageName, false);
        SafeParcelWriter.writeString(parcel, 3, this.origin, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzaep, i16, false);
        SafeParcelWriter.writeLong(parcel, 5, this.creationTimestamp);
        SafeParcelWriter.writeBoolean(parcel, 6, this.active);
        SafeParcelWriter.writeString(parcel, 7, this.triggerEventName, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzaeq, i16, false);
        SafeParcelWriter.writeLong(parcel, 9, this.triggerTimeout);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzaer, i16, false);
        SafeParcelWriter.writeLong(parcel, 11, this.timeToLive);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzaes, i16, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzed(String str, String str2, zzjx zzjxVar, long j16, boolean z16, String str3, zzeu zzeuVar, long j17, zzeu zzeuVar2, long j18, zzeu zzeuVar3) {
        this.packageName = str;
        this.origin = str2;
        this.zzaep = zzjxVar;
        this.creationTimestamp = j16;
        this.active = z16;
        this.triggerEventName = str3;
        this.zzaeq = zzeuVar;
        this.triggerTimeout = j17;
        this.zzaer = zzeuVar2;
        this.timeToLive = j18;
        this.zzaes = zzeuVar3;
    }
}
