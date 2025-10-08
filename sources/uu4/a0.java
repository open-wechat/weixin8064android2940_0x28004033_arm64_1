package uu4;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.storage.emotion.SmileyInfo;

/* loaded from: classes10.dex */
public class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new SmileyInfo(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new SmileyInfo[i16];
    }
}
