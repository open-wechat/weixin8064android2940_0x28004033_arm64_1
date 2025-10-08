package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes11.dex */
public final class zzeu extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeu> CREATOR = new zzev();
    public final String name;
    public final String origin;
    public final zzer zzafq;
    public final long zzagb;

    public zzeu(zzeu zzeuVar, long j16) {
        Preconditions.checkNotNull(zzeuVar);
        this.name = zzeuVar.name;
        this.zzafq = zzeuVar.zzafq;
        this.origin = zzeuVar.origin;
        this.zzagb = j16;
    }

    public final String toString() {
        String str = this.origin;
        String str2 = this.name;
        String strValueOf = String.valueOf(this.zzafq);
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length() + strValueOf.length());
        sb6.append("origin=");
        sb6.append(str);
        sb6.append(",name=");
        sb6.append(str2);
        sb6.append(",params=");
        sb6.append(strValueOf);
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzafq, i16, false);
        SafeParcelWriter.writeString(parcel, 4, this.origin, false);
        SafeParcelWriter.writeLong(parcel, 5, this.zzagb);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzeu(String str, zzer zzerVar, String str2, long j16) {
        this.name = str;
        this.zzafq = zzerVar;
        this.origin = str2;
        this.zzagb = j16;
    }
}
