package xt4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sendtowework.LinkData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e implements Parcelable.Creator {
    public e(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new LinkData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LinkData[i16];
    }
}
