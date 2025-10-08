package fe;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.processes.main.LuggageRemoveTask;
import com.tencent.luggage.sdk.processes.main.RuntimeInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        o.g(parcel, "parcel");
        return new LuggageRemoveTask(RuntimeInfo.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new LuggageRemoveTask[i16];
    }
}
