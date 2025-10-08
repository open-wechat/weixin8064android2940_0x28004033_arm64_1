package xt4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sendtowework.BaseDataToWeWork;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    public b(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new BaseDataToWeWork();
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BaseDataToWeWork[i16];
    }
}
