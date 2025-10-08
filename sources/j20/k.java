package j20;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;

/* loaded from: classes8.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new GameLiveCommonService$IPCLiveControlData(l.valueOf(parcel.readString()), parcel.readString(), parcel.readInt(), parcel.readParcelable(GameLiveCommonService$IPCLiveControlData.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameLiveCommonService$IPCLiveControlData[i16];
    }
}
