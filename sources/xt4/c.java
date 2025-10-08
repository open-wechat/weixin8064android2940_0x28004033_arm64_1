package xt4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sendtowework.FileData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c implements Parcelable.Creator {
    public c(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        Object value = parcel.readValue(Long.TYPE.getClassLoader());
        return new FileData(string, value instanceof Long ? (Long) value : null, parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new FileData[i16];
    }
}
