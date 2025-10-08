package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes11.dex */
public final class zzea implements Parcelable.Creator<zzdz> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzdz createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        boolean z16 = true;
        boolean z17 = true;
        boolean z18 = true;
        boolean z19 = false;
        int i16 = 0;
        boolean z26 = false;
        long j26 = -2147483648L;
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
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 5:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    break;
                case 6:
                    j16 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 7:
                    j17 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 8:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    break;
                case 9:
                    z16 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 10:
                    z19 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 11:
                    j26 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 12:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    break;
                case 13:
                    j18 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 14:
                    j19 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 15:
                    i16 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 16:
                    z17 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 17:
                    z18 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 18:
                    z26 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzdz(strCreateString, strCreateString2, strCreateString3, strCreateString4, j16, j17, strCreateString5, z16, z19, j26, strCreateString6, j18, j19, i16, z17, z18, z26);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzdz[] newArray(int i16) {
        return new zzdz[i16];
    }
}
