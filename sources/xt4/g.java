package xt4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sendtowework.TextData;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g implements Parcelable.Creator {
    public g(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new TextData(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new TextData[i16];
    }
}
