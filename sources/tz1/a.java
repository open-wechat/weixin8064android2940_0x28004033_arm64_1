package tz1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.facedetectlight.Utils.YTAGFaceReflectResult;

/* loaded from: classes6.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new YTAGFaceReflectResult(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new YTAGFaceReflectResult[i16];
    }
}
