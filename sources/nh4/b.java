package nh4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.websearch.api.circlesearch.CircleSearchInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        Boolean boolValueOf;
        o.g(parcel, "parcel");
        Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
        String string = parcel.readString();
        String string2 = parcel.readString();
        if (parcel.readInt() == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
        }
        return new CircleSearchInfo(numValueOf, string, string2, boolValueOf, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CircleSearchInfo[i16];
    }
}
