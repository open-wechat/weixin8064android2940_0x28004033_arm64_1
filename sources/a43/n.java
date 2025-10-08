package a43;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalInputData;

/* loaded from: classes8.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new IPCMBExternalInputData(l.valueOf(parcel.readString()), parcel.readInt(), parcel.readString(), parcel.readParcelable(IPCMBExternalInputData.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new IPCMBExternalInputData[i16];
    }
}
