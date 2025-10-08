package sw2;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveSingleCommentPayload;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(parcel, "parcel");
        long j16 = parcel.readLong();
        long j17 = parcel.readLong();
        long j18 = parcel.readLong();
        long j19 = parcel.readLong();
        long j26 = parcel.readLong();
        if (parcel.readInt() == 0) {
            arrayList = null;
        } else {
            int i16 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList2.add(GameLiveAppbrandEventService$LiveSingleCommentPayload.CREATOR.createFromParcel(parcel));
            }
            arrayList = arrayList2;
        }
        return new GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload(j16, j17, j18, j19, j26, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new GameLiveAppbrandEventService$LiveCommentWrapperInfoPayload[i16];
    }
}
