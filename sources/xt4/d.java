package xt4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sendtowework.ImgData;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    public d(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new ImgData(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new ImgData[i16];
    }
}
