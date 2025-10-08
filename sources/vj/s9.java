package vj;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.api.QueryImageData;

/* loaded from: classes4.dex */
public class s9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new QueryImageData(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new QueryImageData[i16];
    }
}
