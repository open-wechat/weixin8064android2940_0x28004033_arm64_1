package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes11.dex */
public class ConnectionEventCreator implements Parcelable.Creator<ConnectionEvent> {
    public static final int CONTENT_DESCRIPTION = 0;

    @Override // android.os.Parcelable.Creator
    public ConnectionEvent createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i16 = 0;
        int i17 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i16 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 2:
                    j16 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 3:
                case 9:
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
                case 4:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    break;
                case 5:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    break;
                case 6:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    break;
                case 7:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    break;
                case 8:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    break;
                case 10:
                    j17 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 11:
                    j18 = SafeParcelReader.readLong(parcel, header);
                    break;
                case 12:
                    i17 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 13:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new ConnectionEvent(i16, j16, i17, strCreateString, strCreateString2, strCreateString3, strCreateString4, strCreateString5, strCreateString6, j17, j18);
    }

    @Override // android.os.Parcelable.Creator
    public ConnectionEvent[] newArray(int i16) {
        return new ConnectionEvent[i16];
    }
}
