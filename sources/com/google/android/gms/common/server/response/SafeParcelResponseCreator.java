package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes11.dex */
public class SafeParcelResponseCreator implements Parcelable.Creator<SafeParcelResponse> {
    public static final int CONTENT_DESCRIPTION = 0;

    @Override // android.os.Parcelable.Creator
    public SafeParcelResponse createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i16 = 0;
        Parcel parcelCreateParcel = null;
        FieldMappingDictionary fieldMappingDictionary = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                i16 = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId == 2) {
                parcelCreateParcel = SafeParcelReader.createParcel(parcel, header);
            } else if (fieldId != 3) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                fieldMappingDictionary = (FieldMappingDictionary) SafeParcelReader.createParcelable(parcel, header, FieldMappingDictionary.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new SafeParcelResponse(i16, parcelCreateParcel, fieldMappingDictionary);
    }

    @Override // android.os.Parcelable.Creator
    public SafeParcelResponse[] newArray(int i16) {
        return new SafeParcelResponse[i16];
    }
}
