package dv0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;

/* loaded from: classes3.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new BizScreenshotMsgInfo(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new BizScreenshotMsgInfo[i16];
    }
}
