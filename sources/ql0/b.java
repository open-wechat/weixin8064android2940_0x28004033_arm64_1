package ql0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.media.camera.CameraSupportInfo;

/* loaded from: classes10.dex */
public final class b implements Parcelable.Creator {
    public b(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        if (string == null) {
            string = "";
        }
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        String string2 = parcel.readString();
        return new CameraSupportInfo(string, i16, i17, string2 != null ? string2 : "");
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CameraSupportInfo[i16];
    }
}
