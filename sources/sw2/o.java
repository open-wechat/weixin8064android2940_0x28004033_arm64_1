package sw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$SimpleLiveStateChangePayload;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        int i16 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i16);
        for (int i17 = 0; i17 != i16; i17++) {
            linkedHashMap.put(parcel.readString(), Integer.valueOf(parcel.readInt()));
        }
        return new GameLiveAppbrandEventService$SimpleLiveStateChangePayload(linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameLiveAppbrandEventService$SimpleLiveStateChangePayload[i16];
    }
}
