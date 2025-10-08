package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* loaded from: classes11.dex */
public final class zzjx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjx> CREATOR = new zzjy();
    public final String name;
    public final String origin;
    private final int versionCode;
    private final String zzajf;
    public final long zzaqz;
    private final Long zzara;
    private final Float zzarb;
    private final Double zzarc;

    public zzjx(int i16, String str, long j16, Long l16, Float f16, String str2, String str3, Double d16) {
        this.versionCode = i16;
        this.name = str;
        this.zzaqz = j16;
        this.zzara = l16;
        this.zzarb = null;
        if (i16 == 1) {
            this.zzarc = f16 != null ? Double.valueOf(f16.doubleValue()) : null;
        } else {
            this.zzarc = d16;
        }
        this.zzajf = str2;
        this.origin = str3;
    }

    public final Object getValue() {
        Long l16 = this.zzara;
        if (l16 != null) {
            return l16;
        }
        Double d16 = this.zzarc;
        if (d16 != null) {
            return d16;
        }
        String str = this.zzajf;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.versionCode);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.writeLong(parcel, 3, this.zzaqz);
        SafeParcelWriter.writeLongObject(parcel, 4, this.zzara, false);
        SafeParcelWriter.writeFloatObject(parcel, 5, null, false);
        SafeParcelWriter.writeString(parcel, 6, this.zzajf, false);
        SafeParcelWriter.writeString(parcel, 7, this.origin, false);
        SafeParcelWriter.writeDoubleObject(parcel, 8, this.zzarc, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zzjx(zzjz zzjzVar) {
        this(zzjzVar.name, zzjzVar.zzaqz, zzjzVar.value, zzjzVar.origin);
    }

    public zzjx(String str, long j16, Object obj, String str2) {
        Preconditions.checkNotEmpty(str);
        this.versionCode = 2;
        this.name = str;
        this.zzaqz = j16;
        this.origin = str2;
        if (obj == null) {
            this.zzara = null;
            this.zzarb = null;
            this.zzarc = null;
            this.zzajf = null;
            return;
        }
        if (obj instanceof Long) {
            this.zzara = (Long) obj;
            this.zzarb = null;
            this.zzarc = null;
            this.zzajf = null;
            return;
        }
        if (obj instanceof String) {
            this.zzara = null;
            this.zzarb = null;
            this.zzarc = null;
            this.zzajf = (String) obj;
            return;
        }
        if (!(obj instanceof Double)) {
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
        this.zzara = null;
        this.zzarb = null;
        this.zzarc = (Double) obj;
        this.zzajf = null;
    }
}
