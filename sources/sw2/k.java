package sw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LivePlayGamePayLoad;

/* loaded from: classes8.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        return new GameLiveAppbrandEventService$LivePlayGamePayLoad(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameLiveAppbrandEventService$LivePlayGamePayLoad[i16];
    }
}
