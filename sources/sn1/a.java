package sn1;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.cdndownloader.ipc.CDNTaskInfo;

/* loaded from: classes9.dex */
public class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new CDNTaskInfo(parcel, null);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new CDNTaskInfo[i16];
    }
}
