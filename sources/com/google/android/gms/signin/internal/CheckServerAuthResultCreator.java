package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class CheckServerAuthResultCreator implements Parcelable.Creator<CheckServerAuthResult> {
    public static final int CONTENT_DESCRIPTION = 0;

    @Override // android.os.Parcelable.Creator
    public CheckServerAuthResult createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i16 = 0;
        ArrayList arrayListCreateTypedList = null;
        boolean z16 = false;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                i16 = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId == 2) {
                z16 = SafeParcelReader.readBoolean(parcel, header);
            } else if (fieldId != 3) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header, Scope.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new CheckServerAuthResult(i16, z16, arrayListCreateTypedList);
    }

    @Override // android.os.Parcelable.Creator
    public CheckServerAuthResult[] newArray(int i16) {
        return new CheckServerAuthResult[i16];
    }
}
