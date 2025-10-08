package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* loaded from: classes11.dex */
public final class zzv implements Parcelable.Creator<zzu> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzu createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        zzw zzwVar = null;
        String strCreateString = null;
        String strCreateString2 = null;
        int i16 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            int i17 = 1;
            if (fieldId != 1) {
                i17 = 2;
                if (fieldId != 2) {
                    i17 = 3;
                    if (fieldId != 3) {
                        i17 = 4;
                        if (fieldId != 4) {
                            SafeParcelReader.skipUnknownField(parcel, header);
                        } else {
                            strCreateString2 = SafeParcelReader.createString(parcel, header);
                        }
                    } else {
                        strCreateString = SafeParcelReader.createString(parcel, header);
                    }
                } else {
                    zzwVar = (zzw) SafeParcelReader.createParcelable(parcel, header, zzw.CREATOR);
                }
            } else {
                i16 = SafeParcelReader.readInt(parcel, header);
            }
            hashSet.add(Integer.valueOf(i17));
        }
        if (parcel.dataPosition() == iValidateObjectHeader) {
            return new zzu(hashSet, i16, zzwVar, strCreateString, strCreateString2);
        }
        StringBuilder sb6 = new StringBuilder(37);
        sb6.append("Overread allowed size end=");
        sb6.append(iValidateObjectHeader);
        throw new SafeParcelReader.ParseException(sb6.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzu[] newArray(int i16) {
        return new zzu[i16];
    }
}
