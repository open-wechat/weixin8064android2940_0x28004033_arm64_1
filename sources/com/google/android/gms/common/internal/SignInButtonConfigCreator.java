package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes11.dex */
public class SignInButtonConfigCreator implements Parcelable.Creator<SignInButtonConfig> {
    public static final int CONTENT_DESCRIPTION = 0;

    @Override // android.os.Parcelable.Creator
    public SignInButtonConfig createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i16 = 0;
        int i17 = 0;
        Scope[] scopeArr = null;
        int i18 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                i16 = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId == 2) {
                i18 = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId == 3) {
                i17 = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId != 4) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                scopeArr = (Scope[]) SafeParcelReader.createTypedArray(parcel, header, Scope.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new SignInButtonConfig(i16, i18, i17, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public SignInButtonConfig[] newArray(int i16) {
        return new SignInButtonConfig[i16];
    }
}
