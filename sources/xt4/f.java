package xt4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sendtowework.LocationData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f implements Parcelable.Creator {
    public f(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        String string2 = parcel.readString();
        Object value = parcel.readValue(Double.TYPE.getClassLoader());
        Double d16 = value instanceof Double ? (Double) value : null;
        Object value2 = parcel.readValue(Double.TYPE.getClassLoader());
        Double d17 = value2 instanceof Double ? (Double) value2 : null;
        Object value3 = parcel.readValue(Double.TYPE.getClassLoader());
        return new LocationData(string, string2, d16, d17, value3 instanceof Double ? (Double) value3 : null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LocationData[i16];
    }
}
