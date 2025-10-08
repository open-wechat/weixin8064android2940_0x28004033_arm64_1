package jz0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$AAOperationInfoParcel;

/* loaded from: classes7.dex */
public class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NetSceneNewAAQueryPFInfo$AAOperationInfoParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NetSceneNewAAQueryPFInfo$AAOperationInfoParcel[i16];
    }
}
