package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes11.dex */
public final class zzp implements Parcelable.Creator<zzo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        int i16 = 0;
        ArrayList arrayListCreateTypedList = null;
        zzr zzrVar = null;
        int i17 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            int i18 = 1;
            if (fieldId != 1) {
                i18 = 2;
                if (fieldId != 2) {
                    i18 = 3;
                    if (fieldId != 3) {
                        i18 = 4;
                        if (fieldId != 4) {
                            SafeParcelReader.skipUnknownField(parcel, header);
                        } else {
                            zzrVar = (zzr) SafeParcelReader.createParcelable(parcel, header, zzr.CREATOR);
                        }
                    } else {
                        i16 = SafeParcelReader.readInt(parcel, header);
                    }
                } else {
                    arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header, zzu.CREATOR);
                }
            } else {
                i17 = SafeParcelReader.readInt(parcel, header);
            }
            hashSet.add(Integer.valueOf(i18));
        }
        if (parcel.dataPosition() == iValidateObjectHeader) {
            return new zzo(hashSet, i17, arrayListCreateTypedList, i16, zzrVar);
        }
        StringBuilder sb6 = new StringBuilder(37);
        sb6.append("Overread allowed size end=");
        sb6.append(iValidateObjectHeader);
        throw new SafeParcelReader.ParseException(sb6.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzo[] newArray(int i16) {
        return new zzo[i16];
    }
}
