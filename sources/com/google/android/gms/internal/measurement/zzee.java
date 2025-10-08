package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes11.dex */
public final class zzee implements Parcelable.Creator<zzed> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzed createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        String strCreateString2 = null;
        zzjx zzjxVar = null;
        String strCreateString3 = null;
        zzeu zzeuVar = null;
        zzeu zzeuVar2 = null;
        zzeu zzeuVar3 = null;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        boolean z16 = false;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 2:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 3:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    break;
                case 4:
                    zzjxVar = (zzjx) SafeParcelReader.createParcelable(parcel, header, zzjx.CREATOR);
                    break;
                case 5:
                    j16 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 6:
                    z16 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 7:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 8:
                    zzeuVar = (zzeu) SafeParcelReader.createParcelable(parcel, header, zzeu.CREATOR);
                    break;
                case 9:
                    j17 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 10:
                    zzeuVar2 = (zzeu) SafeParcelReader.createParcelable(parcel, header, zzeu.CREATOR);
                    break;
                case 11:
                    j18 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 12:
                    zzeuVar3 = (zzeu) SafeParcelReader.createParcelable(parcel, header, zzeu.CREATOR);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzed(strCreateString, strCreateString2, zzjxVar, j16, z16, strCreateString3, zzeuVar, j17, zzeuVar2, j18, zzeuVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzed[] newArray(int i16) {
        return new zzed[i16];
    }
}
