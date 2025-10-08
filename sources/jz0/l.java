package jz0;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.aa.model.cgi.NetSceneNewAAQueryPFInfo$AALaunchItemParcel;

/* loaded from: classes7.dex */
public class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        return new NetSceneNewAAQueryPFInfo$AALaunchItemParcel(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new NetSceneNewAAQueryPFInfo$AALaunchItemParcel[i16];
    }
}
