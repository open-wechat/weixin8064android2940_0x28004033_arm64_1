package dv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelmulti.SourceImgInfo;

/* loaded from: classes.dex */
public final class x1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new SourceImgInfo(parcel.readString(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SourceImgInfo[i16];
    }
}
